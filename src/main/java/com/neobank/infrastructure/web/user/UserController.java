package com.neobank.infrastructure.web.user;

import com.neobank.application.identity.commands.createUser.CreateUserCommand;
import com.neobank.application.identity.commands.createUser.CreateUserHandler;
import com.neobank.application.identity.queries.GetAllUsersHandler;
import com.neobank.infrastructure.web.user.dto.UserResponse;
import com.neobank.domain.identity.User;
import com.neobank.infrastructure.web.user.dto.CreateUserRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final CreateUserHandler createUserHandler;
    private final GetAllUsersHandler getAllUsersHandler;

    public UserController(CreateUserHandler createUserHandler, GetAllUsersHandler getAllUsersHandler) {
        this.createUserHandler = createUserHandler;
        this.getAllUsersHandler = getAllUsersHandler;
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody CreateUserRequest request) {
        User user = createUserHandler.handle( new CreateUserCommand(
                request.fullName(),
                request.email(),
                request.phone(),
                request.password()
        ));

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(toResponse(user));
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAll() {
        List<User> users = getAllUsersHandler.handle();

        List<UserResponse> responses = users.stream()
                .map(this::toResponse)
                .toList();

        return ResponseEntity.ok(responses);
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getStatus().name()
        );
    }
}
