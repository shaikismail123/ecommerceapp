package com.xyz.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.xyz.ecommerce.service.OrderService;

@WebMvcTest(OrderControllerTest.class)
public class OrderControllerTest {
	
	@Autowired
	MockMvc mvc;
	
	@Autowired
	ObjectMapper mapper;
	
	@MockBean
	OrderService orderService;

}
