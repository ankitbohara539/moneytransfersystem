package com.transaction.moneytransfersystem.service.impl;

import com.transaction.moneytransfersystem.entity.Account;
import com.transaction.moneytransfersystem.exception.AccountNotFoundException;
import com.transaction.moneytransfersystem.exception.PaymentInvalidException;
import com.transaction.moneytransfersystem.mapper.AccountMapper;
import com.transaction.moneytransfersystem.repository.BankRepository;
import com.transaction.moneytransfersystem.resource.request.AccountRequest;
import com.transaction.moneytransfersystem.resource.request.LoadBalanceRequest;
import com.transaction.moneytransfersystem.resource.request.TransferBalanceRequest;
import com.transaction.moneytransfersystem.resource.response.AccountResponse;
import com.transaction.moneytransfersystem.service.BankService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;


@Service
@RequiredArgsConstructor
public class BankAccountService implements BankService {

    private final BankRepository bankRepository;
    private final AccountMapper accountMapper;

    @Override
    public AccountResponse createAccount(AccountRequest request) {

        if (bankRepository.existsByAccountNumber(request.getAccountNumber())) {
            throw new PaymentInvalidException("Account already exists");
        }

        Account account = accountMapper.toEntity(request);
        Account saved = bankRepository.save(account);
        return accountMapper.toResponse(saved);
    }

    @Override
    public BigDecimal getBalance(Long accountNumber) {
        Account account = bankRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with number: " + accountNumber));
        return account.getBalance();
    }

    @Override
    @Transactional
    public AccountResponse loadBalance(Long accountNumber, LoadBalanceRequest request) {
        BigDecimal amount = request.getAmount();
        validateAmount(amount);

        Account account = bankRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with number: " + accountNumber));

        account.setBalance(account.getBalance().add(amount));
        Account updatedAccount = bankRepository.save(account);
        return accountMapper.toResponse(updatedAccount);
    }

    @Override
    @Transactional
    public void transferBalance(TransferBalanceRequest request) {
        Long fromAccountNumber = request.getFromAccountNumber();
        Long toAccountNumber = request.getToAccountNumber();
        BigDecimal amount = request.getAmount();

        validateAmount(amount);

        if (fromAccountNumber.equals(toAccountNumber)) {
            throw new PaymentInvalidException("Source and destination accounts must be different");
        }

        Account fromAccount = bankRepository.findByAccountNumber(fromAccountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Sender account not found: " + fromAccountNumber));

        Account toAccount = bankRepository.findByAccountNumber(toAccountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Receiver account not found: " + toAccountNumber));

        if (fromAccount.getBalance().compareTo(amount) < 0) {
            throw new PaymentInvalidException("Insufficient balance in sender account");
        }

        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        toAccount.setBalance(toAccount.getBalance().add(amount));

        bankRepository.save(fromAccount);
        bankRepository.save(toAccount);
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new PaymentInvalidException("Amount must be greater than zero");
        }
    }


}
