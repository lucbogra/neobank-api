package com.neobank.domain.account;

import com.neobank.domain.account.exceptions.InsufficientBalanceException;
import com.neobank.domain.account.exceptions.InvalidAmountException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Account {

    private final UUID id;
    private final UUID userId;
    private BigDecimal balance;
    private final String currency;
    private AccountStatus status;
    private final LocalDateTime createdAt;

    private Account(UUID id, UUID userId, BigDecimal balance, String currency, AccountStatus status, LocalDateTime createdAt) {
        this.id         = id;
        this.userId     = userId;
        this.balance    = balance;
        this.currency   = currency;
        this.status     = status;
        this.createdAt  = createdAt;
    }

    public static Account create(UUID userId, String currency) {
        return new Account(
                UUID.randomUUID(),
                userId,
                BigDecimal.ZERO, // solde initial = 0
                currency,
                AccountStatus.ACTIVE,
                LocalDateTime.now()
        );
    }

    // Factory : reconstruction depuis persistence
    public static Account reconstitute(UUID id, UUID userId, BigDecimal balance, String currency, AccountStatus status, LocalDateTime createdAt) {
        return new Account(
                id,
                userId,
                balance,
                currency,
                status,
                createdAt
        );
    }

    // Règles métier
    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException();
        }
        this.balance = this.balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException();
        }
        if (this.balance.compareTo(amount) < 0) {
            throw new InsufficientBalanceException();
        }
        this.balance = this.balance.subtract(amount);
    }

    public boolean hasSufficientBalance(BigDecimal amount) {
        return this.balance.compareTo(amount) >= 0;
    }

    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getCurrency() {
        return currency;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
