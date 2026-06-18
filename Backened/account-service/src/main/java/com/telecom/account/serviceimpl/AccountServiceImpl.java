package com.telecom.account.serviceimpl;

import org.springframework.stereotype.Service;

import com.telecom.account.dto.AccountRequest;
import com.telecom.account.entity.Account;
import com.telecom.account.repository.AccountRepository;
import com.telecom.account.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository repository;

    public AccountServiceImpl(AccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public Account create(AccountRequest request) {

        Account account = new Account();

        account.setFullName(request.getFullName());
        account.setMobileNumber(request.getMobileNumber());
        account.setEmail(request.getEmail());
        account.setAddress(request.getAddress());
        account.setAlternateMobile(request.getAlternateMobile());
        account.setAccountStatus("ACTIVE");

        return repository.save(account);
    }

    @Override
    public Account getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Account update(Long id, AccountRequest request) {

        Account account = repository.findById(id).orElse(null);

        if(account == null) {
            return null;
        }

        account.setFullName(request.getFullName());
        account.setMobileNumber(request.getMobileNumber());
        account.setEmail(request.getEmail());
        account.setAddress(request.getAddress());
        account.setAlternateMobile(request.getAlternateMobile());

        return repository.save(account);
    }
}