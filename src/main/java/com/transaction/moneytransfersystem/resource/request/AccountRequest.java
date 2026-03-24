package com.transaction.moneytransfersystem.resource.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountRequest {

	@NotNull(message = "Account number is required")
	@Positive(message = "Account number must be positive")
	private Long accountNumber;

	@NotBlank(message = "Account holder name is required")
	private String accountHolderName;

	@NotNull(message = "Balance is required")
	@DecimalMin(value = "0.00", message = "Balance cannot be negative")
	@Digits(integer = 15, fraction = 2, message = "Balance must be a valid amount with up to 2 decimal places")
	private BigDecimal balance;

	@NotNull(message = "User id is required")
	@Positive(message = "User id must be positive")
	private Long userId;
}
