package com.example.services;

import com.example.entities.Customer;
import com.example.dao.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    public Customer findById(Long id) {
        return customerRepository.findById(id).orElse(null);
    }

    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }

    public Customer update(Long id, Customer updatedCustomer) {
        Customer existingCustomer = customerRepository.findById(id).orElse(null);

        if (existingCustomer != null) {
            // Update the fields of the existing customer with the new values from updatedCustomer
            // For example:
            // existingCustomer.setName(updatedCustomer.getName());
            // existingCustomer.setEmail(updatedCustomer.getEmail());
            // Add more fields as needed

            // Save the updated customer
            return customerRepository.save(existingCustomer);
        }

        return null;
    }

    public void deleteById(Long id) {
        customerRepository.deleteById(id);
    }
}