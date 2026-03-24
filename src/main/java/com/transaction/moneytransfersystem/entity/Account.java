package com.transaction.moneytransfersystem.entity;

import com.transaction.moneytransfersystem.common.BaseEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "account")
public class Account extends BaseEntity {

    @NotNull(message = "Account number is required")
    @Positive(message = "Account number must be positive")
    @Column(name = "account_number", nullable = false, unique = true)
    private Long accountNumber;

    @NotBlank(message = "Account holder name is required")
    @Column(name = "account_holder_name", nullable = false, length = 30)
    private String accountHolderName;

    @NotNull(message = "Balance is required")
    @DecimalMin(value = "0.00", message = "Balance cannot be negative")
    @Digits(integer = 10, fraction = 2, message = "Balance must be a valid amount with up to 2 decimal places")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal balance;

    @NotNull(message = "User is required")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}
