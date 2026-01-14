package com.spring.billingsoftware.service;

import com.spring.billingsoftware.exception.ResourceNotFoundException;
import com.spring.billingsoftware.model.Customer;
import com.spring.billingsoftware.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public Customer addCustomer(Customer customer) {
        int rows = repository.save(customer);
        if (rows == 0) {
            throw new RuntimeException("Failed to insert customer");
        }
        return customer;
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer getCustomerById(int id) {
        Customer customer = repository.findById(id);
        if (customer == null) {
            throw new ResourceNotFoundException("Customer with ID " + id + " not found");
        }
        return customer;
    }

    public boolean deleteCustomer(int id) {
        int rows = repository.deleteById(id);
        if (rows == 0) {
            throw new ResourceNotFoundException("Customer with ID " + id + " not found");
        }
        return true;
    }
}