package com.neobank.domain.account;

import java.util.UUID;

public class AccountNotFoundException extends RuntimeException {

    public AccountNotFoundException(UUID accountId) {
        super("Compte inexistant: " + accountId);
    }
}
