package com.xyz.ecommerce.service;

import org.springframework.stereotype.Service;

import com.xyz.ecommerce.dto.Response;
import com.xyz.ecommerce.dto.SerachProductRequester;

@Service
public interface ProductService {

	public abstract Response searchProducts(String name , int page , int limit);

}
