package com.storemanagement.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CategoryTest {

    @Test
    void testCreateCategory() {
        Category category = new Category("C1", "لوازم التحریر");

        assertEquals("C1", category.getId());
        assertEquals("لوازم التحریر", category.getName());
    }

    @Test
    void testSetters() {
        Category category = new Category();

        category.setId("C2");
        category.setName("مواد غذایی");

        assertEquals("C2", category.getId());
        assertEquals("مواد غذایی", category.getName());
    }

    @Test
    void testEquals() {
        Category c1 = new Category("C1", "A");
        Category c2 = new Category("C1", "B");

        assertEquals(c1, c2);
    }
}
