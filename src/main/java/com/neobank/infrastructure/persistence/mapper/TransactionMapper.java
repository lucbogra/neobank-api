package com.neobank.infrastructure.persistence.mapper;

import com.neobank.domain.transaction.Transaction;
import com.neobank.infrastructure.persistence.entity.TransactionEntity;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {

    public TransactionEntity toEntity(Transaction transaction) {
        return new TransactionEntity(
                transaction.getId(),
                transaction.getFromAccountId(),
                transaction.getToAccountId(),
                transaction.getAmount(),
                transaction.getType(),
                transaction.getStatus(),
                transaction.getCreatedAt()
        );
    }

    public Transaction toDomain(TransactionEntity entity) {
        return Transaction.reconstitute(
                entity.getId(),
                entity.getFromAccountId(),
                entity.getToAccountId(),
                entity.getAmount(),
                entity.getType(),
                entity.getStatus(),
                entity.getCreatedAt()
        );
    }
}
