package com.neobank.domain.account;

public class InvalidAmountException extends RuntimeException {
    public InvalidAmountException() {
        super("Montant invalide");
    }
}
