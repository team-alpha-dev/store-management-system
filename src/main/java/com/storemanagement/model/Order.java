package com.storemanagement.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Order {
    private String id;
    private String customerId;
    private String orderDate;
    private long totalAmount;
    private List<OrderItem> items;

    public Order(){
        this.items=new ArrayList<>();
        this.totalAmount=0;

    }

    public Order(String id, String customerId, String orderDate) {
        this.id = id;
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.totalAmount = 0;
        this.items = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public long getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(long totalAmount) {
        this.totalAmount = totalAmount;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
        recalculateTotalAmount();
    }
    public void addItem(OrderItem item){
        if (item == null) return;
        items.add(item);
        totalAmount+= item.getTotalPrice();



    }


    public void recalculateTotalAmount(){
        long sum = 0;
        for (OrderItem item : items) {
            sum += item.getTotalPrice();
        }
        this.totalAmount = sum;

    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(id, order.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
