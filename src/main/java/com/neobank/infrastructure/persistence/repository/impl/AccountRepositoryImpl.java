package com.neobank.infrastructure.persistence.repository.impl;

import com.neobank.domain.account.Account;
import com.neobank.domain.account.exceptions.AccountNotFoundException;
import com.neobank.domain.account.AccountRepository;
import com.neobank.infrastructure.persistence.mapper.AccountMapper;
import com.neobank.infrastructure.persistence.repository.jpa.JpaAccountRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public class AccountRepositoryImpl implements AccountRepository {

    private final JpaAccountRepository jpaAccountRepository;
    private final AccountMapper accountMapper;

    public AccountRepositoryImpl(JpaAccountRepository jpaAccountRepository, AccountMapper accountStatus) {
        this.jpaAccountRepository   = jpaAccountRepository;
        this.accountMapper          = accountStatus;
    }

    @Override
    public void save(Account account) {
        jpaAccountRepository.save(accountMapper.toEntity(account));
    }

    @Override
    public Account findById(UUID id) {
        return jpaAccountRepository
                .findById(id)
                .map(accountMapper::toDomain)
                .orElseThrow(() -> new AccountNotFoundException(id));
    }

    @Override
    public List<Account> findByUserId(UUID id) {
        return jpaAccountRepository
                .findByUserId(id)
                .stream()
                .map(accountMapper::toDomain)
                .collect(Collectors.toList());
    }
}
