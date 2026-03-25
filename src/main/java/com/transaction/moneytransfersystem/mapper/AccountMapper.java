package com.transaction.moneytransfersystem.mapper;

import com.transaction.moneytransfersystem.entity.Account;
import com.transaction.moneytransfersystem.resource.request.AccountRequest;
import com.transaction.moneytransfersystem.resource.response.AccountResponse;

import java.util.Collections;
import java.util.List;

public class AccountMapper {

	private AccountMapper() {
	}

	public static AccountResponse toResponse(Account account) {
		if (account == null) {
			return null;
		}

		return AccountResponse.builder()
				.id(account.getId())
				.accountNumber(account.getAccountNumber())
				.accountHolderName(account.getAccountHolderName())
				.balance(account.getBalance())
				.build();
	}

	public static List<AccountResponse> toResponseList(List<Account> accounts) {
		if (accounts == null || accounts.isEmpty()) {
			return Collections.emptyList();
		}

		return accounts.stream()
				.map(AccountMapper::toResponse)
				.toList();
	}

	public static Account toEntity(AccountRequest request) {
		if (request == null) {
			return null;
		}

		Account account = new Account();
		account.setAccountNumber(request.getAccountNumber());
		account.setAccountHolderName(request.getAccountHolderName());
		account.setBalance(request.getBalance());
		return account;
	}

	public static void updateEntity(Account account, AccountRequest request) {
		if (account == null || request == null) {
			return;
		}

		account.setAccountNumber(request.getAccountNumber());
		account.setAccountHolderName(request.getAccountHolderName());
		account.setBalance(request.getBalance());
	}
}
