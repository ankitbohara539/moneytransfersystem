package com.transaction.moneytransfersystem.mapper;

import com.transaction.moneytransfersystem.entity.Account;
import com.transaction.moneytransfersystem.entity.User;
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

		Long userId = account.getUser() != null ? account.getUser().getId() : null;

		return AccountResponse.builder()
				.id(account.getId())
				.accountNumber(account.getAccountNumber())
				.accountHolderName(account.getAccountHolderName())
				.balance(account.getBalance())
				.userId(userId)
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

	public static Account toEntity(AccountRequest request, User user) {
		if (request == null) {
			return null;
		}

		Account account = new Account();
		account.setAccountNumber(request.getAccountNumber());
		account.setAccountHolderName(request.getAccountHolderName());
		account.setBalance(request.getBalance());
		account.setUser(user);
		return account;
	}

	public static void updateEntity(Account account, AccountRequest request, User user) {
		if (account == null || request == null) {
			return;
		}

		account.setAccountNumber(request.getAccountNumber());
		account.setAccountHolderName(request.getAccountHolderName());
		account.setBalance(request.getBalance());
		account.setUser(user);
	}
}
