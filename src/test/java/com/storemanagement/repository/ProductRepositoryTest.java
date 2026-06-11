package com.storemanagement.repository;

import com.storemanagement.model.Product;
import com.storemanagement.repository.ProductRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class ProductRepositoryTest {

    private final ProductRepository repository = new ProductRepository();

    @Test
    void testSaveAndFindByCode() {
        Product product = new Product("P1", "Laptop", 20000000, 10, "1");

        repository.save(product);

        Optional<Product> found = repository.findByCode("P1");

        assertTrue(found.isPresent());
        assertEquals("Laptop", found.get().getName());
    }

    @Test
    void testDuplicateProductNotSaved() {
        Product product1 = new Product("P2", "Mouse", 500000, 20, "1");
        Product product2 = new Product("P2", "Mouse2", 600000, 20, "1");

        repository.save(product1);
        repository.save(product2);

        long count = repository.findAll().stream()
                .filter(p -> p.getCode().equals("P2"))
                .count();

        assertEquals(1, count);
    }

    @Test
    void testUpdateProduct() {
        Product product = new Product("P3", "Keyboard", 700000, 15, "1");
        repository.save(product);

        Product updated = new Product("P3", "Keyboard", 800000, 30, "1");

        boolean result = repository.update(updated);

        assertTrue(result);

        Product found = repository.findByCode("P3").get();

        assertEquals(800000, found.getPrice());
        assertEquals(30, found.getStock());
    }

    @Test
    void testDeleteProduct() {
        Product product = new Product("P4", "Monitor", 5000000, 5, "1");
        repository.save(product);

        repository.deleteByCode("P4");

        assertTrue(repository.findByCode("P4").isEmpty());
    }
}
