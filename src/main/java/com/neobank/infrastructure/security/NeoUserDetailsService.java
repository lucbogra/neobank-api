package com.neobank.infrastructure.security;

import com.neobank.domain.identity.User;
import com.neobank.domain.identity.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class NeoUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public NeoUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String userId) throws UsernameNotFoundException  {

            User user = userRepository
                    .findById(UUID.fromString(userId))
                    .orElseThrow(() ->
                            new UsernameNotFoundException("Utilisateur introuvable :" + userId)
                    );

            return org.springframework.security.core.userdetails.User
                    .withUsername(user.getId().toString())
                    .password(user.getPassword())
                    .roles("USER")
                    .build();

    }
}
