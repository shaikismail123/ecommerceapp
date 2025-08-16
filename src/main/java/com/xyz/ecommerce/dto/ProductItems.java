package com.xyz.ecommerce.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductItems {

	@NotNull(message = "Product ID must not be null")
	private Long productId;

	@NotBlank(message = "Quntity  must not be null")
	private String quantity;

}