package com.xyz.ecommerce.service;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.xyz.ecommerce.dto.ApplicationConstants;
import com.xyz.ecommerce.dto.Response;
import com.xyz.ecommerce.dto.SerachProductRequester;
import com.xyz.ecommerce.model.Product;
import com.xyz.ecommerce.repository.ProductRepository;

@Service
public class ProductServiceImplementation implements ProductService {

	ProductRepository productRepository;

	public ProductServiceImplementation(ProductRepository productRepository) {
		this.productRepository = productRepository;

	}

	@Override
	public Response searchProducts(String name, int page, int limit) {
		PageRequest pageRequest = PageRequest.of((page - 1), limit);
		List<Product> categoryWiseData = productRepository.findByNameContains(name, pageRequest);
		if (categoryWiseData.size() > 0) {
			return Response.builder().status(ApplicationConstants.STATUS).message(ApplicationConstants.SUCCESS)
					.code(ApplicationConstants.SUSSESSCODE).responseData(categoryWiseData).build();
		}
		return Response.builder().status(ApplicationConstants.STATUSFAILURE).message(ApplicationConstants.TEXTONLY)
				.code(ApplicationConstants.FAILURECODE).responseData(categoryWiseData).build();
	}

}
