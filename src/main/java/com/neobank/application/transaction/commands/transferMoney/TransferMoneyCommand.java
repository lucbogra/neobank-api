package com.neobank.application.transaction.commands.transferMoney;

import java.math.BigDecimal;
import java.util.UUID;

public record TransferMoneyCommand(
        UUID fromAccountId,
        UUID toAccountId,
        BigDecimal amount
) { }
