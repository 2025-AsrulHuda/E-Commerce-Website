package com.ecommerce;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Check if user exists in database
    public boolean validateUser(
        String username, String password) {

        String sql = 
            "SELECT COUNT(*) FROM users " +
            "WHERE username=? AND password=?";

        int count = jdbcTemplate.queryForObject(
            sql, Integer.class, username, password
        );

        return count > 0;
    }

    // Register new user
    public void registerUser(
        String username, 
        String password, 
        String email) {

        String sql = 
            "INSERT INTO users " +
            "(username, password, email) " +
            "VALUES (?, ?, ?)";

        jdbcTemplate.update(
            sql, username, password, email
        );
    }
}