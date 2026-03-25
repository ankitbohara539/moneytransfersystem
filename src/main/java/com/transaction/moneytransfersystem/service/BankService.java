package com.transaction.moneytransfersystem.service;

import com.transaction.moneytransfersystem.resource.request.AccountRequest;
import com.transaction.moneytransfersystem.resource.request.LoadBalanceRequest;
import com.transaction.moneytransfersystem.resource.request.TransferBalanceRequest;
import com.transaction.moneytransfersystem.resource.response.AccountResponse;

import java.math.BigDecimal;

public interface BankService {

	AccountResponse createAccount(AccountRequest request);

	BigDecimal getBalance(Long accountNumber);

	AccountResponse loadBalance(Long accountNumber, LoadBalanceRequest request);

	void transferBalance(TransferBalanceRequest request);

}
