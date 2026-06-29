package com.neobank.domain.account.exceptions;

public class InvalidAmountException extends RuntimeException {
    public InvalidAmountException() {
        super("Montant invalide");
    }
}
