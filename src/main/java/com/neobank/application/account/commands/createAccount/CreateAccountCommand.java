package com.neobank.application.account.commands.createAccount;

import java.util.UUID;

public record CreateAccountCommand(
        UUID userId,
        String currency
) {}
