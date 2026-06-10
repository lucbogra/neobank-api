package com.neobank.domain.account;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AccountRepository {

    void save(Account account);

    Account findById(UUID id);

    List<Account> findByUserId(UUID userId);
}
