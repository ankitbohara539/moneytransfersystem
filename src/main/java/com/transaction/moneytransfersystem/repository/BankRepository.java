package com.transaction.moneytransfersystem.repository;

import com.transaction.moneytransfersystem.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;
import java.util.Optional;

public interface BankRepository extends JpaRepository<Account, Long> {

	Optional<Account> findByAccountNumber(Long accountNumber);

	boolean existsByAccountNumber(Long accountNumber);

	List<Account> findAllByUserId(Long userId);



}
