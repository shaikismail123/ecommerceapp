package com.xyz.ecommerce.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SerachProductRequester {

	@NotBlank(message = "Name must not be blank")
	private String productName;

	@Min(value = 0, message = "Page number must be zero or positive")
	private int pageNo;

	@Min(value = 1, message = "Limit must be at least 1")
	private int limit;

}