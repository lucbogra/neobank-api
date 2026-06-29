package com.neobank.application.identity.commands.login;

public class InvalidCredentialException extends RuntimeException {
    public InvalidCredentialException() {
        super("Identifiants invalides.");
    }
}
