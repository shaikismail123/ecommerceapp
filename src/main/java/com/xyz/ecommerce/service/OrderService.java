package com.xyz.ecommerce.service;

import org.springframework.stereotype.Service;

import com.xyz.ecommerce.dto.ProductRequester;
import com.xyz.ecommerce.dto.Response;

@Service
public interface OrderService {

	public abstract Response placeOrder(ProductRequester productRequester) throws Exception;

	public abstract Response latestFiveOrders(Long customerId) throws Exception;

}
