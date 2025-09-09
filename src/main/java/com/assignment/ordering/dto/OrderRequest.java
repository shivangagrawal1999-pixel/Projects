package com.assignment.ordering.dto;

import com.assignment.ordering.entity.OrderItem;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class OrderRequest {
    @NotBlank
    private String customerName;

    @NotEmpty
    private List<OrderItem> items = new ArrayList<>();


    private BigDecimal totalAmount;

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public @NotEmpty List<OrderItem> getItems() {
        return items;
    }

    public void setItems(@NotEmpty List<OrderItem> items) {
        this.items = items;
    }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
}