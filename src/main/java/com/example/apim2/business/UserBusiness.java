package com.example.apim2.business;

import com.example.apim2.entity.UserEntity;
import com.example.apim2.repository.UserRepository;
import dto.acountapi.User;
import jakarta.inject.Inject;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import static com.example.apim2.mapper.UserMapper.toDto;
import static com.example.apim2.mapper.UserMapper.toEntity;

@Service
public class UserBusiness {

    @Inject
    private UserRepository userRepository;

    public void registerUser(UserEntity userEntity) {
        try {
            User existingUser = userRepository.getUserByUsername(userEntity.getUsername());
            if (existingUser != null) {
                throw new IllegalArgumentException("Username already exists");
            }
        } catch (EmptyResultDataAccessException e) {
        }
        userRepository.addUser(toDto(userEntity));
    }

    public UserEntity login(UserEntity userEntity) {
        try {
            User dbUser = userRepository.getUserByUsername(userEntity.getUsername());
            String storedPassword = userRepository.getPasswordByUsername(userEntity.getUsername());

            if (!storedPassword.equals(userEntity.getPassword())) {
                throw new IllegalArgumentException("Invalid credentials");
            }

            return toEntity(dbUser);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid credentials");
        }
    }

    public UserEntity getUserById(String id) {
        User userDto = userRepository.getUserById(id);
        return toEntity(userDto);
    }

    public UserEntity updateUser(String id, UserEntity userUpdateEntity) {
        User currentDto = userRepository.getUserById(id);

        if (userUpdateEntity.getEmail() != null) {
            currentDto.setEmail(userUpdateEntity.getEmail());
        }
        if (userUpdateEntity.getFirstName() != null) {
            currentDto.setFirstName(userUpdateEntity.getFirstName());
        }
        if (userUpdateEntity.getLastName() != null) {
            currentDto.setLastName(userUpdateEntity.getLastName());
        }

        return toEntity(userRepository.updateUser(currentDto));
    }

    public void deleteUser(String id) {
        userRepository.getUserById(id);
        userRepository.deleteUser(id);
    }
}