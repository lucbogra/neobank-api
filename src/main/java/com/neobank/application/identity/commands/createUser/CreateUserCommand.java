package com.neobank.application.identity.commands.createUser;

public record CreateUserCommand (
        String fullName,
        String email,
        String phone,
        String password
) {
    public CreateUserCommand {
        if(fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Le nom complet est obligatoire");
        }
        if(email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email invalide");
        }
        if(phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("Le téléphone est obligatoire");
        }
        if(password == null || password.isBlank()) {
            throw new IllegalArgumentException("Le mot de passe est obligatoire");
        }
        if(password.length() < 8) {
            throw new IllegalArgumentException("Le mot de passe doit contenir au moins 8 caractères.");
        }
    }
}
