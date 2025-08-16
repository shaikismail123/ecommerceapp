package com.xyz.ecommerce.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductRequester {

	@NotNull(message = "Customer ID must not be null")
	private Long customerId;

	@NotBlank(message = "Customer Account Number is required.")
	@Pattern(regexp = "\\d+", message = "Customer Account Number must contain only digits.")
	private String fromAccountNo;

	@NotEmpty(message = "product items must be add..!")
	@Valid
	private List<ProductItems> productItems;

}
