package com.transaction.moneytransfersystem.service.impl;

import com.transaction.moneytransfersystem.entity.Account;
import com.transaction.moneytransfersystem.mapper.AccountMapper;
import com.transaction.moneytransfersystem.repository.BankRepository;
import com.transaction.moneytransfersystem.resource.request.AccountRequest;
import com.transaction.moneytransfersystem.resource.response.AccountResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BankAccountServiceTest {

    @Mock
    private BankRepository bankRepository;

    @Mock
    private AccountMapper accountMapper;

    @InjectMocks
    private BankAccountService bankAccountService;

    private AccountRequest request;
    private Account account;
    private Account saved;
    private AccountResponse response;

//    @BeforeEach
//    void init() {
//        request = new AccountRequest();
//        request.setAccountNumber(1001l);
//        account = new Account();
//        saved = new Account();
//        response = new AccountResponse();
//    }
}