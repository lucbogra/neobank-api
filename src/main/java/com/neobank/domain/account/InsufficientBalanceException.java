package com.neobank.domain.account;

public class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException() {
        super("Solde insuffisant");
    }
}
