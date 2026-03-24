package com.transaction.moneytransfersystem.controller;
import com.transaction.moneytransfersystem.resource.request.UserRequest;
import com.transaction.moneytransfersystem.resource.response.AccountResponse;
import com.transaction.moneytransfersystem.resource.response.UserResponse;
import com.transaction.moneytransfersystem.service.BankService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class AccountController {

	private final BankService bankService;

	@PostMapping("/create-users")
	public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(bankService.createUser(request));
	}

	@GetMapping("/users/{userId}")
	public UserResponse getUserById(@PathVariable Long userId) {
		return bankService.getUserById(userId);
	}

	@GetMapping("/users")
	public List<UserResponse> getAllUsers() {
		return bankService.getAllUsers();
	}

	@PutMapping("/users/{userId}")
	public UserResponse updateUser(@PathVariable Long userId, @Valid @RequestBody UserRequest request) {
		return bankService.updateUser(userId, request);
	}

	@DeleteMapping("/users/{userId}")
	public ResponseEntity<Void> deleteUser(@PathVariable Long userId) {
		bankService.deleteUser(userId);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/accounts/{accountNumber}/balance")
	public Map<String, BigDecimal> getBalance(@PathVariable Long accountNumber) {
		BigDecimal balance = bankService.getBalance(accountNumber);
		return Map.of("balance", balance);
	}

	@PostMapping("/accounts/{accountNumber}/load")
	public AccountResponse loadBalance(@PathVariable Long accountNumber, @RequestParam BigDecimal amount) {
		return bankService.loadBalance(accountNumber, amount);
	}

	@PostMapping("/accounts/transfer")
	public ResponseEntity<Void> transferBalance(
			@RequestParam Long fromAccountNumber,
			@RequestParam Long toAccountNumber,
			@RequestParam BigDecimal amount
	) {
		bankService.transferBalance(fromAccountNumber, toAccountNumber, amount);
		return ResponseEntity.ok().build();
	}

}
