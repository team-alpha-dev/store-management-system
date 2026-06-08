package com.storemanagement.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void testCreateOrder() {

        Order order =
                new Order("ORD1","CU1","1403/03/18");

        assertEquals("ORD1", order.getId());
        assertEquals("CU1", order.getCustomerId());
        assertEquals("1403/03/18", order.getOrderDate());
    }

    @Test
    void testAddItemUpdatesTotalAmount() {

        Order order =
                new Order("ORD1","CU1","1403/03/18");

        OrderItem item1 =
                new OrderItem("P1","دفتر",2,50000);

        OrderItem item2 =
                new OrderItem("P2","خودکار",1,20000);

        order.addItem(item1);
        order.addItem(item2);

        assertEquals(120000, order.getTotalAmount());
    }

    @Test
    void testRecalculateTotalAmount() {

        Order order =
                new Order("ORD1","CU1","1403/03/18");

        OrderItem item1 =
                new OrderItem("P1","دفتر",1,50000);

        OrderItem item2 =
                new OrderItem("P2","خودکار",2,20000);

        order.addItem(item1);
        order.addItem(item2);

        order.recalculateTotalAmount();

        assertEquals(90000, order.getTotalAmount());
    }
}
