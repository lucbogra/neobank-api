package com.neobank.infrastructure.persistence.mapper;

import com.neobank.domain.identity.User;
import com.neobank.infrastructure.persistence.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toDomain(UserEntity entity) {
        return User.reconstitute(
                entity.getId(),
                entity.getFullName(),
                entity.getEmail(),
                entity.getPhone(),
                entity.getPassword(),
                entity.getStatus(),
                entity.getCreatedAt()
        );
    }

    public UserEntity toEntity(User user) {
        return new UserEntity(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhone(),
                user.getPassword(),
                user.getStatus(),
                user.getCreatedAt()
        );
    }
}
