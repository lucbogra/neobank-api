package com.neobank.domain.account.exceptions;

import java.util.UUID;

public class AccountNotFoundException extends RuntimeException {

    public AccountNotFoundException(UUID accountId) {
        super("Compte inexistant: " + accountId);
    }
}
