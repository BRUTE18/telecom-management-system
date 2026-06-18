package com.telecom.account.service;

import com.telecom.account.dto.AccountRequest;
import com.telecom.account.entity.Account;

public interface AccountService {

    Account create(AccountRequest request);

    Account getById(Long id);

    Account update(Long id, AccountRequest request);
}