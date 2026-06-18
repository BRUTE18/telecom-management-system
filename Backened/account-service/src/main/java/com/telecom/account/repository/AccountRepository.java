package com.telecom.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.telecom.account.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
}