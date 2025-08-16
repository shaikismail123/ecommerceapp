package com.xyz.ecommerce.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.xyz.ecommerce.dto.Response;
import com.xyz.ecommerce.service.ProductService;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping(value = "/api")
public class ProductController {

	private Logger logger = LoggerFactory.getLogger(ProductController.class);
	ObjectMapper mapper = new ObjectMapper();

	private ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;

	}

	@GetMapping("/getProducts")
	public ResponseEntity<Response> searchProducts(
			@RequestParam @NotBlank(message = "Product name must not be blank") String productName,
			@RequestParam @Min(value = 0, message = "Page number must be zero or positive") int page,
			@RequestParam @Min(value = 1, message = "Limit must be at least 1") int limit) throws Exception {

		logger.info("Cursor entered into searchProducts method with productName: {}", productName);
		return ResponseEntity.status(HttpStatus.OK).body(productService.searchProducts(productName, page, limit));
	}

}
