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
        return repository.save(customer);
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
        boolean deleted = repository.deleteById(id);
        if (!deleted) {
            throw new ResourceNotFoundException("Customer with ID " + id + " not found");
        }
        return true;
    }
}