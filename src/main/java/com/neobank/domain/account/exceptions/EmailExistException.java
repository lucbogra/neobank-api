package com.neobank.domain.account.exceptions;

public class EmailExistException extends RuntimeException {
    public EmailExistException() {
      super("Email déjà utilisé");
    }
}
