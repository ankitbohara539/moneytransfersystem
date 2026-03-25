package com.transaction.moneytransfersystem.controller;
import com.transaction.moneytransfersystem.resource.request.AccountRequest;
import com.transaction.moneytransfersystem.resource.request.LoadBalanceRequest;
import com.transaction.moneytransfersystem.resource.request.TransferBalanceRequest;
import com.transaction.moneytransfersystem.resource.response.AccountResponse;
import com.transaction.moneytransfersystem.service.BankService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.math.BigDecimal;
import java.util.Map;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class AccountController {

	private final BankService bankService;

	@PostMapping("/accounts")
	public ResponseEntity<AccountResponse> createAccount(@Valid @RequestBody AccountRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(bankService.createAccount(request));
	}

	@GetMapping("/accounts/{accountNumber}/balance")
	public Map<String, BigDecimal> getBalance(@PathVariable Long accountNumber) {
		BigDecimal balance = bankService.getBalance(accountNumber);
		return Map.of("balance", balance);
	}

	@PostMapping("/accounts/{accountNumber}/load")
	public AccountResponse loadBalance(@PathVariable Long accountNumber, @Valid @RequestBody LoadBalanceRequest request) {
		return bankService.loadBalance(accountNumber, request);
	}

	@PostMapping("/accounts/transfer")
	public ResponseEntity<Map<String, String>> transferBalance(@Valid @RequestBody TransferBalanceRequest request) {
		bankService.transferBalance(request);
		return ResponseEntity.ok(Map.of("message", "Balance transfer successful yo account bata " + request.getFromAccountNumber() + " yo ma " + request.getToAccountNumber()));
	}

}
