package com.xyz.ecommerce.clientrequest;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.xyz.ecommerce.dto.TransactionDto;
import com.xyz.ecommerce.dto.TransactionResponse;

@FeignClient(name = "TRANSACTION", url = "http://localhost:9090/api/")
public interface TransactionRequest {

	@PostMapping(value = "/transaction")
	TransactionResponse transaction(@RequestBody TransactionDto transactionDto);
}
