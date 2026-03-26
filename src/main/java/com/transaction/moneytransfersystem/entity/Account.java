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

    @Column(name = "account_number", nullable = false, unique = true)
    private Long accountNumber;
    @Column(name = "account_holder_name", nullable = false, length = 30)
    private String accountHolderName;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal balance;
}
