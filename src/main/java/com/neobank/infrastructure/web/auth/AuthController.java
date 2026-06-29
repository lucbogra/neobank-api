package com.neobank.infrastructure.web.auth;

import com.neobank.application.identity.commands.createUser.CreateUserCommand;
import com.neobank.application.identity.commands.createUser.CreateUserHandler;
import com.neobank.application.identity.commands.login.LoginCommand;
import com.neobank.application.identity.commands.login.LoginHandler;
import com.neobank.infrastructure.web.auth.dto.LoginRequest;
import com.neobank.infrastructure.web.auth.dto.RegisterRequest;
import com.neobank.infrastructure.web.auth.dto.TokenResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final CreateUserHandler createUserHandler;
    private final LoginHandler loginHandler;

    public AuthController(
            CreateUserHandler createUserHandler,
            LoginHandler loginHandler
    ) {
        this.createUserHandler = createUserHandler;
        this.loginHandler = loginHandler;
    }

    @RequestMapping("/register")
    public ResponseEntity<Void> register(@RequestBody RegisterRequest request) {
        createUserHandler.handle(new CreateUserCommand(
                request.fullName(),
                request.email(),
                request.phone(),
                request.password()
        ));

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .build();
    }

    @RequestMapping("/login")
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest request) {
        String token = loginHandler.handle(new LoginCommand(
                request.email(),
                request.password()
        ));

        return ResponseEntity.ok(new TokenResponse(token));
    }
}

