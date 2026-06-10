package com.neobank.infrastructure.persistence.mapper;

import com.neobank.domain.account.Account;
import com.neobank.infrastructure.persistence.entity.AccountEntity;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

    public AccountEntity toEntity(Account account) {
        return new AccountEntity(
                account.getId(),
                account.getUserId(),
                account.getBalance(),
                account.getCurrency(),
                account.getStatus(),
                account.getCreatedAt()
        );
    }

    public Account toDomain(AccountEntity entity) {
        return Account.reconstitute(
                entity.getId(),
                entity.getUserId(),
                entity.getBalance(),
                entity.getCurrency(),
                entity.getStatus(),
                entity.getCreatedAt()
        );
    }
}
