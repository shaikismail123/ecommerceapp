package com.xyz.ecommerce.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.xyz.ecommerce.clientrequest.TransactionRequest;
import com.xyz.ecommerce.dto.ApplicationConstants;
import com.xyz.ecommerce.dto.LatestOrderDetailsResponse;
import com.xyz.ecommerce.dto.OrdersResponse;
import com.xyz.ecommerce.dto.ProductItems;
import com.xyz.ecommerce.dto.ProductRequester;
import com.xyz.ecommerce.dto.Response;
import com.xyz.ecommerce.dto.TransactionDto;
import com.xyz.ecommerce.dto.TransactionResponse;
import com.xyz.ecommerce.globalexception.CustomerIdNotFoundException;
import com.xyz.ecommerce.model.Customer;
import com.xyz.ecommerce.model.Order;
import com.xyz.ecommerce.model.OrderItem;
import com.xyz.ecommerce.model.Product;
import com.xyz.ecommerce.repository.CustomerRepository;
import com.xyz.ecommerce.repository.OrderRepository;
import com.xyz.ecommerce.repository.ProductRepository;

import feign.FeignException;

@Service
public class OrderServiceImplementation implements OrderService {

	@Value("${customer.error}")
	String errorMessage;

	@Value("${to.account}")
	String toAccountNo;

	@Value("${account.no}")
	String accountNotExist;

	@Value("${success}")
	String success;

	@Value("${pending}")
	String pending;

	@Value("${paymentMessage}")
	String paymentMessage;

	private Logger logger = LoggerFactory.getLogger(OrderServiceImplementation.class);
	ObjectMapper mapper = new ObjectMapper();

	private OrderRepository orderRepository;

	private CustomerRepository customerRepository;

	private ProductRepository productRepository;

	private TransactionRequest transactionRequest;

	public OrderServiceImplementation(OrderRepository orderRepository, CustomerRepository customerRepository,
			ProductRepository productRepository, TransactionRequest transactionRequest) {
		this.orderRepository = orderRepository;
		this.customerRepository = customerRepository;
		this.productRepository = productRepository;
		this.transactionRequest = transactionRequest;
	}

	@Override
	@Transactional
	public Response placeOrder(ProductRequester productRequester) throws Exception {
		Customer customer = customerRepository.findById(productRequester.getCustomerId())
				.orElseThrow(() -> new CustomerIdNotFoundException("Customer not found"));
		Order order = new Order();
		order.setCustomerId(customer);
		order.setStatus(pending);
		double totalAmount = 0.0;
		List<OrderItem> orderItems = new ArrayList<>();
		for (ProductItems productItem : productRequester.getProductItems()) {
			Optional<Product> productOpt = productRepository.findById(productItem.getProductId());
			if (productOpt.isPresent()) {
				Product product = productOpt.get();
				double price = product.getPrice();
				int quantity = Integer.parseInt(productItem.getQuantity());
				totalAmount += price * quantity;
				OrderItem item = new OrderItem();
				item.setOrder(order);
				item.setPrice(price);
				item.setProductId(product.getProductId());
				item.setQuantity(quantity);
				orderItems.add(item);
			}
		}

		order.setItems(orderItems);
		order.setTotalAmount(totalAmount);
		orderRepository.save(order);
		TransactionDto transactionDto = TransactionDto.builder().amount(String.valueOf(totalAmount))
				.fromAccountNo(productRequester.getFromAccountNo()).toAccountNo(toAccountNo)
				.description("paymentMessage").build();

		try {
			logger.info("Calling bank app...");
			TransactionResponse transaction = transactionRequest.transaction(transactionDto);
			logger.info("Bank response: {}", mapper.writeValueAsString(transaction));

			if ("Transfer Successfull..!".equals(transaction.getTransactionMsg())) {
				order.setStatus(success);
				orderRepository.save(order);
				return Response.builder().status(ApplicationConstants.STATUS)
						.message(ApplicationConstants.ORDERDETAILSSUCCESS).code(ApplicationConstants.SUSSESSCODE)
						.responseData(transaction).build();
			}
			return Response.builder().status(ApplicationConstants.STATUSFAILURE)
					.message(ApplicationConstants.ORDERDETAILSFAILURE).code(ApplicationConstants.FAILURECODE)
					.responseData(transaction).build();

		} catch (FeignException.BadRequest ex) {
			return Response.builder().status(ApplicationConstants.STATUSFAILURE).code(ApplicationConstants.FAILURECODE)
					.responseData(ex.contentUTF8()).build();
		}
	}

	@Override
	public Response latestFiveOrders(Long customerId) throws Exception {
		Customer customer = customerRepository.findById(customerId).orElseThrow(() -> {
			return new CustomerIdNotFoundException("Customer ID not found: " + customerId);
		});
		List<Order> recentOrders = orderRepository.findTop5ByCustomerIdOrderByOrderDateDesc(customer);
		if (recentOrders.isEmpty()) {
			return Response.builder().status(ApplicationConstants.STATUSFAILURE)
					.message(ApplicationConstants.ORDERDETAILSFAILURE).code(ApplicationConstants.FAILURECODE)
					.responseData(null).build();
		}
		List<LatestOrderDetailsResponse> orderDetails = recentOrders.stream()
				.map(order -> LatestOrderDetailsResponse.builder().orderId(String.valueOf(order.getOrderId()))
						.orderDate(String.valueOf(order.getOrderDate()))
						.totalAmount(String.valueOf(order.getTotalAmount())).build())
				.collect(Collectors.toList());

		OrdersResponse response = OrdersResponse.builder().customerId(String.valueOf(customerId))
				.latestOrderDetailsResponse(orderDetails).build();

		return Response.builder().status(ApplicationConstants.STATUS).message(ApplicationConstants.SUCCESS)
				.code(ApplicationConstants.SUSSESSCODE).responseData(response).build();
	}

}
