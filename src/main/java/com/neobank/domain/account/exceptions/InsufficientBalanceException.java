package com.neobank.domain.account.exceptions;

public class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException() {
        super("Solde insuffisant");
    }
}
