package com.neobank.infrastructure.persistence.entity;

import com.neobank.domain.account.AccountStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "accounts")
public class AccountEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID userId;

    @Column(nullable = false)
    private BigDecimal balance;

    @Column(nullable = false)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountStatus status;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected AccountEntity(){}

    public AccountEntity(UUID id, UUID userId, BigDecimal balance, String currency, AccountStatus status, LocalDateTime createdAt) {
        this.id         = id;
        this.userId     = userId;
        this.balance    = balance;
        this.currency   = currency;
        this.status     = status;
        this.createdAt  = createdAt;
    }

    public UUID getId()                  { return id; }
    public UUID getUserId()              { return userId; }
    public BigDecimal getBalance()       { return balance; }
    public String getCurrency()          { return currency; }
    public AccountStatus getStatus()     { return status; }
    public LocalDateTime getCreatedAt()  { return createdAt; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
    public void setStatus(AccountStatus status) { this.status = status; }
}
