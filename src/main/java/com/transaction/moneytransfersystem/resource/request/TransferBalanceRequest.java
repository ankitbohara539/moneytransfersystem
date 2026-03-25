package com.transaction.moneytransfersystem.resource.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransferBalanceRequest {

    @NotNull(message = "From account number is required")
    @Positive(message = "From account number must be positive")
    private Long fromAccountNumber;

    @NotNull(message = "To account number is required")
    @Positive(message = "To account number must be positive")
    private Long toAccountNumber;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than zero")
    @Digits(integer = 15, fraction = 2, message = "Amount must be a valid value with up to 2 decimal places")
    private BigDecimal amount;
}

