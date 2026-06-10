package com.neobank.infrastructure.persistence.entity;

import com.neobank.domain.transaction.TransactionStatus;
import com.neobank.domain.transaction.TransactionType;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "transactions")
public class TransactionEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID fromAccountId;

    @Column(nullable = false)
    private UUID toAccountId;

    @Column(nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionStatus status;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected TransactionEntity() {}

    public TransactionEntity( UUID id, UUID fromAccountId, UUID toAccountId, BigDecimal amount, TransactionType type, TransactionStatus status, LocalDateTime createdAt) {
        this.id             = id;
        this.fromAccountId  = fromAccountId;
        this.toAccountId    = toAccountId;
        this.amount         = amount;
        this.type           = type;
        this.status         = status;
        this.createdAt      = createdAt;
    }

    public UUID getId()                      { return id; }
    public UUID getFromAccountId()           { return fromAccountId; }
    public UUID getToAccountId()             { return toAccountId; }
    public BigDecimal getAmount()            { return amount; }
    public TransactionType getType()         { return type; }
    public TransactionStatus getStatus()     { return status; }
    public LocalDateTime getCreatedAt()      { return createdAt; }
    public void setStatus(TransactionStatus status) { this.status = status; }
}
