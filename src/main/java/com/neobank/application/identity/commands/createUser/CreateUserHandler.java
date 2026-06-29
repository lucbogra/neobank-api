package com.neobank.application.identity.commands.createUser;

import com.neobank.domain.account.exceptions.EmailExistException;
import com.neobank.domain.identity.User;
import com.neobank.domain.identity.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CreateUserHandler {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public CreateUserHandler(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository     = userRepository;
        this.passwordEncoder    = passwordEncoder;
    }

    public User handle(CreateUserCommand command) {

        // Vérifier que l'email n'existe pas déjà
        userRepository.findByEmail(command.email())
                .ifPresent(u -> {
                    throw new EmailExistException();
                });

        // Hasher le mot de passe
        String password = passwordEncoder.encode(command.password());

        User user = User.create(
                command.fullName(),
                command.email(),
                command.phone(),
                password
        );

        userRepository.save(user);
        return user;
    }
}
