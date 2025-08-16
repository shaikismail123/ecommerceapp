package com.xyz.ecommerce.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.xyz.ecommerce.dto.ProductRequester;
import com.xyz.ecommerce.dto.Response;
import com.xyz.ecommerce.service.OrderService;

@RestController
@RequestMapping(value = "/api")
public class OrderController {

	private Logger logger = LoggerFactory.getLogger(OrderController.class);
	ObjectMapper mapper = new ObjectMapper();

	private OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	@PostMapping(value = "/buyProducts")
	public ResponseEntity<Response> buyProducts(@Validated @RequestBody ProductRequester productRequester)
			throws Exception {
		logger.info("Cusor enter in to the controller searchProducts method inside ===> "
				+ mapper.writeValueAsString(productRequester));
		return ResponseEntity.status(HttpStatus.OK).body(orderService.placeOrder(productRequester));
	}

	@GetMapping(value = "/latestFiveOrders/{customerId}")
	public ResponseEntity<Response> latestFiveOrders(@PathVariable Long customerId) throws Exception {
		logger.info("Cusor enter in to the controller latestFiveOrders method inside ===> "
				+ mapper.writeValueAsString(customerId));
		return ResponseEntity.status(HttpStatus.OK).body(orderService.latestFiveOrders(customerId));
	}

}
