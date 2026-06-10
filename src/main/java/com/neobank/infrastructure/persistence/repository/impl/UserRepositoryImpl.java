package com.neobank.infrastructure.persistence.repository.impl;

import com.neobank.domain.identity.User;
import com.neobank.domain.identity.UserRepository;
import com.neobank.infrastructure.persistence.mapper.UserMapper;
import com.neobank.infrastructure.persistence.repository.jpa.JpaUserRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Primary
@Repository
public class UserRepositoryImpl implements UserRepository {

    private JpaUserRepository jpaUserRepository;
    private UserMapper userMapper;

    public UserRepositoryImpl(JpaUserRepository jpaUserRepository, UserMapper userMapper) {
        this.jpaUserRepository = jpaUserRepository;
        this.userMapper = userMapper;
    }

    @Override
    public void save(User user) {
        jpaUserRepository
                .save(userMapper.toEntity(user));
    }

    @Override
    public Optional<User> findById(UUID id) {
       return jpaUserRepository
               .findById(id)
               .map(userMapper::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaUserRepository
                .findByEmail(email)
                .map(userMapper::toDomain);
    }

    @Override
    public List<User> findAll() {
        return jpaUserRepository
                .findAll()
                .stream()
                .map(userMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public User getById(UUID id) {
        return UserRepository.super.getById(id);
    }
}
