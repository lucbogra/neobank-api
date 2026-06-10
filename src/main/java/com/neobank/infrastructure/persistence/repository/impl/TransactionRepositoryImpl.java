package com.neobank.infrastructure.persistence.repository.impl;

import com.neobank.domain.transaction.Transaction;
import com.neobank.domain.transaction.TransactionRepository;
import com.neobank.infrastructure.persistence.mapper.TransactionMapper;
import com.neobank.infrastructure.persistence.repository.jpa.JpaTransactionRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public class TransactionRepositoryImpl implements TransactionRepository {

    private final JpaTransactionRepository jpaTransactionRepository;
    private final TransactionMapper transactionMapper;

    public TransactionRepositoryImpl(
            JpaTransactionRepository jpaTransactionRepository,
            TransactionMapper transactionMapper
    ) {
        this.jpaTransactionRepository = jpaTransactionRepository;
        this.transactionMapper = transactionMapper;
    }

    @Override
    public void save(Transaction transaction) {
        jpaTransactionRepository.save(transactionMapper.toEntity(transaction));
    }

    @Override
    public Optional<Transaction> findById(UUID id) {
        return jpaTransactionRepository
                .findById(id)
                .map(transactionMapper::toDomain);
    }

    @Override
    public List<Transaction> findByAccountId(UUID accountId) {
        return jpaTransactionRepository
                .findByAccountId(accountId)
                .stream()
                .map(transactionMapper::toDomain)
                .collect(Collectors.toList());
    }
}
