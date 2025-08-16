package com.xyz.ecommerce.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProductDto {

	@NotBlank(message = "Product name is required")
	@Size(max = 255, message = "Product name must be less than 255 characters")
	private String name;

	@Size(max = 1000, message = "Description must be less than 1000 characters")
	private String description;

	@NotNull(message = "Price is required")
	@DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
	private Double price;

	@NotNull(message = "Stock is required")
	@Min(value = 0, message = "Stock cannot be negative")
	private Integer stock;

	@NotBlank(message = "Category is required")
	@Size(max = 100, message = "Category must be less than 100 characters")
	private String category;

}
