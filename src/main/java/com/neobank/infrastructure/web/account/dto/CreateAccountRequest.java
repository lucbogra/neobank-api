package com.neobank.infrastructure.web.account.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record CreateAccountRequest(

        @NotBlank(message = "l'ID de l'utilisateur est requis")
        UUID userId,

        @NotBlank(message = "la devise est requise")
        String currency
) { }
