package com.assignment.ordering.dto;

public class OrderStatusResponse {
    private Long id;
    private String status;

    public OrderStatusResponse(Long id, String status) {
        this.id = id;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getStatus() { return status; }
}