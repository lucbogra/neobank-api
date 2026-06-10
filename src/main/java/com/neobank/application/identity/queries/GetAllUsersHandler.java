package com.neobank.application.identity.queries;

import com.neobank.domain.identity.User;
import com.neobank.domain.identity.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetAllUsersHandler {

    private final UserRepository userRepository;

    public GetAllUsersHandler(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> handle() {
        return this.userRepository.findAll();
    }
}
