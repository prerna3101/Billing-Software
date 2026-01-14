package com.spring.billingsoftware.repository;

import com.spring.billingsoftware.model.Customer;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CustomerRepository {

    private final JdbcTemplate jdbcTemplate;

    public CustomerRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int save(Customer c) {
        String sql = "INSERT INTO customer (id, name, phone, email, address) VALUES (?,?,?,?,?)";
        return jdbcTemplate.update(sql,
                c.getId(),
                c.getName(),
                c.getPhone(),
                c.getEmail(),
                c.getAddress());
    }

    public List<Customer> findAll() {
        String sql = "SELECT * FROM customer";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Customer c = new Customer();
            c.setId(rs.getInt("id"));
            c.setName(rs.getString("name"));
            c.setPhone(rs.getString("phone"));
            c.setEmail(rs.getString("email"));
            c.setAddress(rs.getString("address"));
            return c;
        });
    }

    public Customer findById(int id) {
        String sql = "SELECT * FROM customer WHERE id=?";
        List<Customer> customers = jdbcTemplate.query(sql, new Object[]{id}, (rs, rowNum) -> {
            Customer c = new Customer();
            c.setId(rs.getInt("id"));
            c.setName(rs.getString("name"));
            c.setPhone(rs.getString("phone"));
            c.setEmail(rs.getString("email"));
            c.setAddress(rs.getString("address"));
            return c;
        });
        return customers.isEmpty() ? null : customers.get(0);
    }

    public int deleteById(int id) {
        String sql = "DELETE FROM customer WHERE id=?";
        return jdbcTemplate.update(sql, id);
    }
}