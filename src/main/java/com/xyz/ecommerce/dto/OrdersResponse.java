package com.xyz.ecommerce.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdersResponse {

	private String customerId;

	private List<LatestOrderDetailsResponse> latestOrderDetailsResponse;

}
