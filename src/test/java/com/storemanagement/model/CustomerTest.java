package com.storemanagement.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    @Test
    void testCreateCustomer() {

        Customer customer =
                new Customer("CU1","علی","محمدی","09120000000");

        assertEquals("CU1", customer.getId());
        assertEquals("علی", customer.getFirstName());
        assertEquals("محمدی", customer.getLastName());
        assertEquals("09120000000", customer.getMobile());
    }

    @Test
    void testSetters() {

        Customer customer = new Customer();

        customer.setId("CU2");
        customer.setFirstName("رضا");
        customer.setLastName("کریمی");
        customer.setMobile("09121111111");

        assertEquals("CU2", customer.getId());
        assertEquals("رضا", customer.getFirstName());
        assertEquals("کریمی", customer.getLastName());
        assertEquals("09121111111", customer.getMobile());
    }
}
