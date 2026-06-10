package com.neobank.application.identity.commands.createUser;

import com.neobank.domain.identity.User;
import com.neobank.domain.identity.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateUserHandler {

    private final UserRepository userRepository;

    public CreateUserHandler(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User handle(CreateUserCommand command) {
        User user = User.create(
                command.fullName(),
                command.email(),
                command.phone()
        );

        userRepository.save(user);
        return user;
    }
}
