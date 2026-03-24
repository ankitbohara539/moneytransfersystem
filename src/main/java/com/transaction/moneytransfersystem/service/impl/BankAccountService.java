package com.transaction.moneytransfersystem.service.impl;

import com.transaction.moneytransfersystem.entity.Account;
import com.transaction.moneytransfersystem.entity.User;
import com.transaction.moneytransfersystem.exception.AccountNotFoundException;
import com.transaction.moneytransfersystem.exception.PaymentInvalidException;
import com.transaction.moneytransfersystem.exception.UserNotFoundException;
import com.transaction.moneytransfersystem.mapper.AccountMapper;
import com.transaction.moneytransfersystem.mapper.UserMapper;
import com.transaction.moneytransfersystem.repository.BankRepository;
import com.transaction.moneytransfersystem.repository.UserRepository;
import com.transaction.moneytransfersystem.resource.request.UserRequest;
import com.transaction.moneytransfersystem.resource.response.AccountResponse;
import com.transaction.moneytransfersystem.resource.response.UserResponse;
import com.transaction.moneytransfersystem.service.BankService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;


@Service
@RequiredArgsConstructor
public class BankAccountService implements BankService {
    private final BankRepository bankRepository;
    private final UserRepository userRepository;

    @Override
    public UserResponse createUser(UserRequest request) {
        User user = UserMapper.toEntity(request);
        User savedUser = userRepository.save(user);
        return UserMapper.toResponse(savedUser);
    }

    @Override
    public UserResponse getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
        return UserMapper.toResponse(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return UserMapper.toResponseList(userRepository.findAll());
    }

    @Override
    public UserResponse updateUser(Long userId, UserRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));

        UserMapper.updateEntity(user, request);
        User updatedUser = userRepository.save(user);
        return UserMapper.toResponse(updatedUser);
    }

    @Override
    public void deleteUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException("User not found with id: " + userId);
        }
        userRepository.deleteById(userId);
    }

    @Override
    public BigDecimal getBalance(Long accountNumber) {
        Account account = bankRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with number: " + accountNumber));
        return account.getBalance();
    }

    @Override
    @Transactional
    public AccountResponse loadBalance(Long accountNumber, BigDecimal amount) {
        validateAmount(amount);

        Account account = bankRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with number: " + accountNumber));

        account.setBalance(account.getBalance().add(amount));
        Account updatedAccount = bankRepository.save(account);
        return AccountMapper.toResponse(updatedAccount);
    }

    @Override
    @Transactional
    public void transferBalance(Long fromAccountNumber, Long toAccountNumber, BigDecimal amount) {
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
