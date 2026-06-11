package com.storemanagement.repository;

import com.storemanagement.model.Customer;
import com.storemanagement.repository.CustomerRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerRepositoryTest {

    private final CustomerRepository repository = new CustomerRepository();

    @Test
    void testSaveAndFindById() {
        Customer customer = new Customer("C1", "Ali", "Ahmadi", "09120000000");

        repository.save(customer);

        Optional<Customer> found = repository.findById("C1");

        assertTrue(found.isPresent());
    }

    @Test
    void testFindByMobile() {
        Customer customer = new Customer("C2", "Sara", "Mohammadi", "09121111111");
        repository.save(customer);

        Optional<Customer> found = repository.findByMobile("09121111111");

        assertTrue(found.isPresent());
    }

    @Test
    void testUpdateCustomer() {
        Customer customer = new Customer("C3", "Reza", "Karimi", "09123333333");
        repository.save(customer);

        Customer updated = new Customer("C3", "Reza", "Karimi", "09124444444");

        boolean result = repository.update(updated);

        assertTrue(result);

        Customer found = repository.findById("C3").get();

        assertEquals("09124444444", found.getMobile());
    }

    @Test
    void testDeleteCustomer() {
        Customer customer = new Customer("C4", "Nima", "Jafari", "09125555555");
        repository.save(customer);

        repository.deleteById("C4");

        assertTrue(repository.findById("C4").isEmpty());
    }
}
