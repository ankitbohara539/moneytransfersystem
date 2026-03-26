package com.transaction.moneytransfersystem.mapper;


import com.transaction.moneytransfersystem.entity.Account;
import com.transaction.moneytransfersystem.resource.request.AccountRequest;
import com.transaction.moneytransfersystem.resource.response.AccountResponse;
import org.mapstruct.Mapper;
import org.springframework.context.annotation.Configuration;


@Configuration
@Mapper(componentModel = "spring")
public interface AccountMapper {
    Account toEntity(AccountRequest dto);
    AccountResponse toResponse(Account entity);
}
