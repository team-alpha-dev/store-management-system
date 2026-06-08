package com.storemanagement.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderItemTest {

    @Test
    void testTotalPriceCalculation() {

        OrderItem item =
                new OrderItem("P1","دفتر",3,50000);

        assertEquals(150000, item.getTotalPrice());
    }

    @Test
    void testQuantityChangeUpdatesTotalPrice() {

        OrderItem item =
                new OrderItem("P1","دفتر",2,50000);

        item.setQuantity(4);

        assertEquals(200000, item.getTotalPrice());
    }

    @Test
    void testUnitPriceChangeUpdatesTotalPrice() {

        OrderItem item =
                new OrderItem("P1","دفتر",2,50000);

        item.setUnitPrice(60000);

        assertEquals(120000, item.getTotalPrice());
    }
}
