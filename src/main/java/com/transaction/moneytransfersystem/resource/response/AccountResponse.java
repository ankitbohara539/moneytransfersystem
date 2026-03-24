package com.transaction.moneytransfersystem.resource.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Builder
@AllArgsConstructor
public class AccountResponse {

	private Long id;
	private Long accountNumber;
	private String accountHolderName;
	private BigDecimal balance;
	private Long userId;
}
