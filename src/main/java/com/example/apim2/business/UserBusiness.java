package com.example.apim2.business;

import com.example.apim2.repository.UserRepository;

import dto.acountapi.User;
import jakarta.inject.Inject;
import org.springframework.stereotype.Service;


@Service
public class UserBusiness {

    @Inject
    private UserRepository userRepository;

    public User registerUser(User user) {
        // Vérifier si l'utilisateur existe déjà
        try {
            User existingUser = userRepository.getUserByUsername(user.getUsername());
            if (existingUser != null) {
                throw new IllegalArgumentException("Username already exists");
            }
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            // OK, l'utilisateur n'existe pas
        }

        // TODO: En production, hasher le password avec BCrypt
        // String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());
        // user.setPassword(hashedPassword);

        User createdUser = userRepository.addUser(user);
        // NE PAS retourner le password !
        createdUser.setPassword(null);
        return createdUser;
    }

    public User login(User user) {
        try {
            // Récupérer l'utilisateur
            User dbUser = userRepository.getUserByUsername(user.getUsername());

            // Récupérer le password
            String storedPassword = userRepository.getPasswordByUsername(user.getUsername());

            // TODO: En production, vérifier avec BCrypt
            // if (!BCrypt.checkpw(user.getPassword(), storedPassword)) {
            //   throw new IllegalArgumentException("Invalid credentials");
            // }

            if (!storedPassword.equals(user.getPassword())) {
                throw new IllegalArgumentException("Invalid credentials");
            }

            // NE PAS retourner le password !
            dbUser.setPassword(null);
            return dbUser;
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid credentials");
        }
    }

    public User getUserById(String id) {
        User user = userRepository.getUserById(id);
        // NE PAS retourner le password !
        user.setPassword(null);
        return user;
    }

    public User updateUser(String id, User userUpdate) {
        User user = userRepository.getUserById(id);

        // Mettre à jour les champs
        if (userUpdate.getEmail() != null) {
            user.setEmail(userUpdate.getEmail());
        }
        if (userUpdate.getFirstName() != null) {
            user.setFirstName(userUpdate.getFirstName());
        }
        if (userUpdate.getLastName() != null) {
            user.setLastName(userUpdate.getLastName());
        }

        User updatedUser = userRepository.updateUser(user);
        // NE PAS retourner le password !
        updatedUser.setPassword(null);
        return updatedUser;
    }

    public void deleteUser(String id) {
        // Vérifier que l'utilisateur existe
        userRepository.getUserById(id);
        userRepository.deleteUser(id);
    }
}