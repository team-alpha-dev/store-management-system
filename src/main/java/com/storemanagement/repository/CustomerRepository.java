package com.storemanagement.repository;

import com.storemanagement.model.Customer;
import com.storemanagement.util.FileUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class CustomerRepository {

    private static final String FILE_PATH = "data/customers.json";

    public List<Customer> findAll() {
        return FileUtils.readListFromFile(FILE_PATH, Customer.class);
    }

    public void save(Customer customer) {
        List<Customer> customers = findAll();
        boolean exists = customers.stream()
                .anyMatch(c -> c.getId().equals(customer.getId()));

        if (!exists) {
            customers.add(customer);
            FileUtils.writeToFile(FILE_PATH, customers);
        } else {
            System.out.println("Customer with ID " + customer.getId() + " already exists.");
        }
    }

    public Optional<Customer> findById(String id) {
        return findAll()
                .stream()
                .filter(customer -> customer.getId().equals(id))
                .findFirst();
    }

    public Optional<Customer> findByMobile(String mobile) {
        return findAll()
                .stream()
                .filter(customer -> customer.getMobile().equals(mobile))
                .findFirst();
    }
    public List<Customer> findByFullName(String firstName,String lastName) {
        return findAll()
                .stream()
                .filter(customer -> customer.getFirstName().equals(firstName)&&customer.getLastName().equals(lastName))
                .toList();
    }

    public void deleteById(String id) {
        List<Customer> customers = findAll();
        boolean removed = customers.removeIf(customer -> customer.getId().equals(id));

        if (removed) {
            FileUtils.writeToFile(FILE_PATH, customers);
        } else {
            System.out.println("Customer with ID " + id + " not found for deletion.");
        }
    }

    public void deleteByMobile(String mobileNumber) {
        List<Customer> customers = findAll();
        boolean removed = customers.removeIf(customer -> customer.getMobile().equals(mobileNumber));

        if (removed) {
            FileUtils.writeToFile(FILE_PATH, customers);
        } else {
            System.out.println("Customer with mobile number " + mobileNumber + " not found for deletion.");
        }
    }

    public boolean update(Customer updatedCustomer) {
        List<Customer> customers = findAll();

        Optional<Customer> existingCustomer = customers.stream()
                .filter(c -> c.getId().equals(updatedCustomer.getId()))
                .findFirst();

        if (existingCustomer.isPresent()) {
            Customer customerToUpdate = existingCustomer.get();

            customerToUpdate.setFirstName(updatedCustomer.getFirstName());
            customerToUpdate.setLastName(updatedCustomer.getLastName());
            customerToUpdate.setMobile(updatedCustomer.getMobile());

            FileUtils.writeToFile(FILE_PATH, customers);
            return true;
        } else {
            System.out.println("Customer with ID " + updatedCustomer.getId() + " not found for update.");
            return false;
        }
    }
}
