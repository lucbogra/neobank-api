package com.neobank.application.identity.commands.login;

public record LoginCommand(
        String email,
        String password
) {}
