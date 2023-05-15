package com.example.controllers;

import com.example.entities.Customer;
import com.example.services.CustomerService;
import com.example.dao.CountryRepository;
import com.example.dao.DivisionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.entities.Country;
import com.example.entities.Division;
import java.net.URL;

import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "http://localhost:4200")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private DivisionRepository divisionRepository;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllCustomers() {
        List<Customer> customers = customerService.findAll();
        Map<String, List<Customer>> embeddedCustomers = new HashMap<>();
        embeddedCustomers.put("customers", customers);

        Map<String, Object> responseBody = new HashMap<>();
        responseBody.put("_embedded", embeddedCustomers);

        return new ResponseEntity<>(responseBody, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        Customer customer = customerService.findById(id);
        return new ResponseEntity<>(customer, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@Valid @RequestBody Map<String, Object> customerData) {
        try {
            //Debugging statement to test
            System.out.println("Received customer data: " + customerData);

            // Parse the country URL and extract the ID
            Object countryObj = customerData.get("country");
            String countryUrlStr = countryObj instanceof String ? (String) countryObj : null;
            Long countryId = null;
            if (countryUrlStr != null) {
                URL countryUrl = new URL(countryUrlStr);
                String[] countryPathParts = countryUrl.getPath().split("/");
                countryId = Long.parseLong(countryPathParts[countryPathParts.length - 1]);
            }

            // Do the same for the division URL
            Object divisionObj = customerData.get("division");
            String divisionUrlStr = divisionObj instanceof String ? (String) divisionObj : null;
            Long divisionId = null;
            if (divisionUrlStr != null) {
                URL divisionUrl = new URL(divisionUrlStr);
                String[] divisionPathParts = divisionUrl.getPath().split("/");
                divisionId = Long.parseLong(divisionPathParts[divisionPathParts.length - 1]);
            }

            // Get the country and division objects by their IDs
            Country country = countryRepository.findById(countryId).orElse(null);
            Division division = divisionRepository.findById(divisionId).orElse(null);

            // Create a new Customer object and set its properties from the received data
            Customer customer = new Customer();
            customer.setFirstName((String) customerData.get("firstName"));
            customer.setLastName((String) customerData.get("lastName"));
            customer.setAddress((String) customerData.get("address"));
            customer.setPostal_code((String) customerData.get("postal_code"));
            customer.setPhone((String) customerData.get("phone"));
            customer.setDivision(division);

            // Save the new customer
            Customer newCustomer = customerService.save(customer);
            return new ResponseEntity<>(newCustomer, HttpStatus.CREATED);

        } catch (Exception e) {
            // Log the exception and return an error response
            System.err.println("Error creating customer: " + e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id, @Valid @RequestBody Customer updatedCustomer) {
        Customer updated = customerService.update(id, updatedCustomer);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long id) {
        customerService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}