package com.spring.billingsoftware.repository;

import com.spring.billingsoftware.model.Customer;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CustomerRepository {
    private final List<Customer> list = new ArrayList<>();
    private int nextId = 1;

    public Customer save(Customer customer) {
        customer.setId(nextId++);
        list.add(customer);
        return customer;
    }

    public List<Customer> findAll() {
        return list;
    }

    public Customer findById(int id) {
        return list.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }

    public boolean deleteById(int id) {
        return list.removeIf(c -> c.getId() == id);
    }
}