package com.example.apim2.business;

import com.example.apim2.entity.UserEntity;
import com.example.apim2.repository.UserRepository;
import com.example.apim2.utils.JwtUtils;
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

            User existingUser = userRepository.getUserByEmail(userEntity.getEmail());
            if (existingUser != null) {
                throw new IllegalArgumentException("Email already exists");
            }
        } catch (EmptyResultDataAccessException e) {

        }
        userRepository.addUser(toDto(userEntity));
    }

    public String login(UserEntity userEntity) {
        try {

            User dbUser = userRepository.getUserByEmail(userEntity.getEmail());

            if (!dbUser.getPassword().equals(userEntity.getPassword())) {
                throw new IllegalArgumentException("Invalid credentials");
            }

            return new JwtUtils().generateToken(dbUser.getEmail());

        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid credentials");
        }
    }

    public boolean isTokenValid(String token) {
        try {
            new JwtUtils().validateToken(token);
            return true;
        } catch (Exception e) {
            return false;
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