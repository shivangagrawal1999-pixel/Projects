package com.assignment.ordering.dto;

import com.assignment.ordering.entity.OrderItem;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrderResponse {
    private Long id;
    private String customerName;
    private List<OrderItem> items = new ArrayList<>();
    private BigDecimal totalAmount;
    private LocalDateTime orderTime;
    private String status;

    public OrderResponse(Long id, String customerName, List<OrderItem> items, BigDecimal totalAmount, LocalDateTime orderTime, String status) {
        this.id = id;
        this.customerName = customerName;
        this.items = items;
        this.totalAmount = totalAmount;
        this.orderTime = orderTime;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public List<OrderItem> getItems() { return items; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public LocalDateTime getOrderTime() { return orderTime; }
    public String getStatus() { return status; }
}