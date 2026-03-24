package com.transaction.moneytransfersystem.repository;

import com.transaction.moneytransfersystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

