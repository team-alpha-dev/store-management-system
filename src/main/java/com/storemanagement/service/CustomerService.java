package com.storemanagement.service;

import com.storemanagement.model.Customer;
import com.storemanagement.repository.CustomerRepository;
import com.storemanagement.util.Validators;

import java.util.List;
import java.util.Optional;

public class CustomerService extends AbstractService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public void createCustomer(Customer customer) {
        Validators.validateCustomer(customer);
        customerRepository.save(customer);
        notifyObservers();
    }

    public Optional<Customer> findCustomerById(String id) {

        return customerRepository.findById(id);
    }

    public void updateCustomer(Customer customer) {
        Validators.validateCustomer(customer);

        boolean updated = customerRepository.update(customer);
        if (!updated) {
            throw new IllegalArgumentException("Customer not found for update.");
        }

        notifyObservers();
    }

    public void removeCustomer(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("Input for removal cannot be empty.");
        }

        if (Validators.isValidMobile(input)) {
            customerRepository.deleteByMobile(input);
        } else {
            customerRepository.deleteById(input);
        }

        notifyObservers();
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
}
