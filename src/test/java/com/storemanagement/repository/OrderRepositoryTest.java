package com.storemanagement.repository;

import com.storemanagement.model.Order;
import com.storemanagement.model.OrderItem;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class OrderRepositoryTest {

    private final OrderRepository repository = new OrderRepository();

    @Test
    void testSaveOrderAndFindById() {
        Order order = new Order("O1", "C1", "2024-01-01");

        order.addItem(new OrderItem("P1", "Product 1", 2, 1000));
        order.addItem(new OrderItem("P2", "Product 2", 1, 500));

        repository.save(order);

        Optional<Order> found = repository.findById("O1");

        assertTrue(found.isPresent());
        assertEquals(2500, found.get().getTotalAmount());
    }

    @Test
    void testFindByCustomerId() {
        Order order = new Order("O2", "C10", "2024-01-02");
        repository.save(order);

        List<Order> orders = repository.findByCustomerId("C10");

        assertFalse(orders.isEmpty());
        assertEquals("O2", orders.get(0).getId());
    }

    @Test
    void testUpdateOrder() {
        Order order = new Order("O3", "C20", "2024-01-03");
        repository.save(order);

        Order updated = new Order("O3", "C30", "2024-01-10");
        updated.addItem(new OrderItem("P3", "Product 3", 1, 700));

        boolean result = repository.update(updated);

        assertTrue(result);

        Order found = repository.findById("O3").get();

        assertEquals("C30", found.getCustomerId());
        assertEquals("2024-01-10", found.getOrderDate());
        assertEquals(700, found.getTotalAmount());
    }

    @Test
    void testDeleteOrder() {
        Order order = new Order("O4", "C50", "2024-01-04");
        repository.save(order);

        repository.deleteById("O4");

        Optional<Order> found = repository.findById("O4");

        assertTrue(found.isEmpty());
    }
}
