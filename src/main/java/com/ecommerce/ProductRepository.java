package com.ecommerce;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    RowMapper<Product> productRowMapper = 
        (rs, rowNum) -> {
        Product product = new Product(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("description"),
            rs.getDouble("price"),
            rs.getString("image")
        );
        return product;
    };

    // Get all products
    public List<Product> getAllProducts() {
        String sql = "SELECT * FROM products";
        return jdbcTemplate.query(
            sql, productRowMapper
        );
    }

    // Get product by id
    public Product getProductById(int id) {
        String sql = 
            "SELECT * FROM products WHERE id=?";
        return jdbcTemplate.queryForObject(
            sql, productRowMapper, id
        );
    }

    // Add new product
    public void addProduct(
        String name,
        String description,
        double price,
        String image) {

        String sql = 
            "INSERT INTO products " +
            "(name, description, price, image) " +
            "VALUES (?, ?, ?, ?)";

        jdbcTemplate.update(
            sql, name, description, price, image
        );
    }

    // Delete product
    public void deleteProduct(int id) {
        String sql = 
            "DELETE FROM products WHERE id=?";
        jdbcTemplate.update(sql, id);
    }
}