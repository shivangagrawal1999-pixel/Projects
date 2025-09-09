package com.assignment.ordering.service;

import com.assignment.ordering.dto.OrderRequest;
import com.assignment.ordering.dto.OrderResponse;
import com.assignment.ordering.dto.OrderStatusResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {
    OrderResponse placeOrder(OrderRequest request);
    Page<OrderResponse> getAllOrders(Pageable pageable);
    OrderStatusResponse getOrderStatus(Long id);
    OrderStatusResponse updateStatus(Long id, String status);
}