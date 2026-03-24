package com.transaction.moneytransfersystem.service;

import com.transaction.moneytransfersystem.resource.request.UserRequest;
import com.transaction.moneytransfersystem.resource.response.AccountResponse;
import com.transaction.moneytransfersystem.resource.response.UserResponse;

import java.math.BigDecimal;
import java.util.List;

public interface BankService {

	UserResponse createUser(UserRequest request);

	UserResponse getUserById(Long userId);

	List<UserResponse> getAllUsers();

	UserResponse updateUser(Long userId, UserRequest request);

	void deleteUser(Long userId);

	BigDecimal getBalance(Long accountNumber);

	AccountResponse loadBalance(Long accountNumber, BigDecimal amount);

	void transferBalance(Long fromAccountNumber, Long toAccountNumber, BigDecimal amount);

}
