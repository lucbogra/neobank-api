package com.neobank.application.identity.commands.login;

import com.neobank.application.shared.port.TokenService;
import com.neobank.domain.identity.User;
import com.neobank.domain.identity.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginHandler {

    private final UserRepository userRepository;
    private final TokenService tokenService;
    private final PasswordEncoder passwordEncoder;

    public LoginHandler(
            UserRepository userRepository,
            TokenService tokenService,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository     = userRepository;
        this.tokenService       = tokenService;
        this.passwordEncoder    = passwordEncoder;
    }

    public String handle(LoginCommand command) {
        // 1. Trouver l'utilisateur
        User user = userRepository.findByEmail(command.email())
                .orElseThrow(InvalidCredentialException::new);

        // 2. vérifier le mot de passe
        if(!passwordEncoder.matches(command.password(), user.getPassword())) {
            throw new InvalidCredentialException();
        }

        // 3. Générer le token avec l'objet User
        return tokenService.generateToken(user);
    }
}
