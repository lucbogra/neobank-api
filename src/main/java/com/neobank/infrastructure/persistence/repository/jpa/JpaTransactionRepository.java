package com.neobank.infrastructure.persistence.repository.jpa;

import com.neobank.infrastructure.persistence.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface JpaTransactionRepository extends JpaRepository<TransactionEntity, UUID> {

    // Transactions d'un compte (émises OU reçues)
    @Query("SELECT t FROM TransactionEntity t WHERE t.fromAccountId = :accountId OR t.toAccountId = :accountId")
    List<TransactionEntity> findByAccountId(@Param("accountId") UUID accountId);
}
