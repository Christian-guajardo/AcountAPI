package com.example.apim2.repository;


import dto.acountapi.User;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class UserRepository {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public UserRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final String SQL_INSERT_USER =
            "INSERT INTO users (username, email, password, firstName, lastName, active) " +
                    "VALUES (:username, :email, :password, :firstName, :lastName, :active)";

    private static final String SQL_GET_USER_BY_ID =
            "SELECT id, username, email, firstName, lastName, active " +
                    "FROM users WHERE id = :id";

    private static final String SQL_GET_USER_BY_USERNAME =
            "SELECT id, username, email, firstName, lastName, active " +
                    "FROM users WHERE username = :username";

    private static final String SQL_GET_PASSWORD_BY_USERNAME =
            "SELECT password FROM users WHERE username = :username";

    private static final String SQL_UPDATE_USER =
            "UPDATE users SET email = :email, firstName = :firstName, lastName = :lastName " +
                    "WHERE id = :id";

    private static final String SQL_DELETE_USER =
            "DELETE FROM users WHERE id = :id";

    public User addUser(User user) {
        Map<String, Object> params = new HashMap<>();
        params.put("username", user.getUsername());
        params.put("email", user.getEmail());
        params.put("password", user.getPassword());
        params.put("firstName", user.getFirstName());
        params.put("lastName", user.getLastName());
        params.put("active", true);

        jdbcTemplate.update(SQL_INSERT_USER, params);
        return user;
    }

    public User getUserById(String id) {
        Map<String, Object> params = new HashMap<>();
        params.put("id", id);

        return jdbcTemplate.queryForObject(SQL_GET_USER_BY_ID, params, (rs, rowNum) -> {
            User user = new User();
            user.setId(rs.getLong("id"));
            user.setUsername(rs.getString("username"));
            user.setEmail(rs.getString("email"));
            user.setFirstName(rs.getString("firstName"));
            user.setLastName(rs.getString("lastName"));
            user.setActive(rs.getBoolean("active"));
            return user;
        });
    }

    public User getUserByUsername(String username) {
        Map<String, Object> params = new HashMap<>();
        params.put("username", username);

        return jdbcTemplate.queryForObject(SQL_GET_USER_BY_USERNAME, params, (rs, rowNum) -> {
            User user = new User();
            user.setId(rs.getLong("id"));
            user.setUsername(rs.getString("username"));
            user.setEmail(rs.getString("email"));
            user.setFirstName(rs.getString("firstName"));
            user.setLastName(rs.getString("lastName"));
            user.setActive(rs.getBoolean("active"));
            return user;
        });
    }

    public String getPasswordByUsername(String username) {
        Map<String, Object> params = new HashMap<>();
        params.put("username", username);

        return jdbcTemplate.queryForObject(SQL_GET_PASSWORD_BY_USERNAME, params, String.class);
    }

    public User updateUser(User user) {
        Map<String, Object> params = new HashMap<>();
        params.put("id", user.getId());
        params.put("email", user.getEmail());
        params.put("firstName", user.getFirstName());
        params.put("lastName", user.getLastName());

        jdbcTemplate.update(SQL_UPDATE_USER, params);
        return user;
    }

    public void deleteUser(String id) {
        Map<String, Object> params = new HashMap<>();
        params.put("id", id);
        jdbcTemplate.update(SQL_DELETE_USER, params);
    }
}