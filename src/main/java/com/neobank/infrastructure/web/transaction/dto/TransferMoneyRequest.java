package com.neobank.infrastructure.web.transaction.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
import java.util.UUID;

public record TransferMoneyRequest(

        @NotBlank(message = "L'ID de l'émetteur est requis")
        UUID fromAccountId,

        @NotBlank(message = "L'ID du récepteur est requis")
        UUID toAccountId,

        @NotBlank(message = "Le montant de la transaction est requise")
        @DecimalMin(value = "0.01", message = "Le montant doit être supérieur à 0")
        BigDecimal amount
) { }
