package com.storemanagement.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void testCreateProduct() {
        Product product = new Product("P1","دفتر",50000,10,"C1");

        assertEquals("P1", product.getCode());
        assertEquals("دفتر", product.getName());
        assertEquals(50000, product.getPrice());
        assertEquals(10, product.getStock());
        assertEquals("C1", product.getCategoryId());
    }

    @Test
    void testSetters() {
        Product product = new Product();

        product.setCode("P2");
        product.setName("خودکار");
        product.setPrice(20000);
        product.setStock(50);
        product.setCategoryId("C1");

        assertEquals("P2", product.getCode());
        assertEquals("خودکار", product.getName());
        assertEquals(20000, product.getPrice());
        assertEquals(50, product.getStock());
        assertEquals("C1", product.getCategoryId());
    }
}
