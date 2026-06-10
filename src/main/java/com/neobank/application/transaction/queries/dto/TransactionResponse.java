package com.neobank.application.transaction.queries.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record TransactionResponse(
        UUID id,
        UUID fromAccountId,
        UUID toAccountId,
        BigDecimal amount,
        String type,
        String status,
        LocalDateTime createdAt
) {
}
