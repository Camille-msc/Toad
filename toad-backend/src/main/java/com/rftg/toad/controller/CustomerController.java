package com.rftg.toad.controller;

import com.rftg.toad.model.Customer;
import com.rftg.toad.service.CustomerService;
import com.rftg.toad.dto.LoginRequest;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/customers")
@CrossOrigin(origins = "*")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Integer id) {
        return customerService.getCustomerById(id);
    }

    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerService.saveCustomer(customer);
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable Integer id, @RequestBody Customer customer) {
        customer.setCustomerId(id);
        return customerService.saveCustomer(customer);
    }

    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable Integer id) {
        customerService.deleteCustomer(id);
    }

    @PostMapping("/verify")
    public Map<String, Integer> verifyCredentials(@RequestBody LoginRequest loginRequest) {
        Integer customerId = customerService.verifyCredentials(loginRequest.getEmail(), loginRequest.getPassword());
        Map<String, Integer> response = new HashMap<>();
        response.put("customerId", customerId);
        return response;
    }
}
