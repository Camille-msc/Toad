package com.rftg.toad.service;

import com.rftg.toad.model.Customer;
import com.rftg.toad.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Integer id) {
        return customerRepository.findById(id).orElse(null);
    }

    public Customer saveCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public void deleteCustomer(Integer id) {
        customerRepository.deleteById(id);
    }

    // Retourne l'ID du customer si un customer existe et que le mot de passe passé en entrée
    // est égale à celui de la BDD
    // sinon, retourne -1
    public Integer verifyCredentials(String email, String password) {
        return customerRepository.findByEmail(email)
                .map(customer -> {
                    if (customer.getPassword() != null && customer.getPassword().equals(password)) {
                        return customer.getCustomerId();
                    } else {
                        return -1;
                    }
                })
                .orElse(-1);
    }
}
