package com.assignment.ordering.service.impl;

import com.assignment.ordering.dto.OrderRequest;
import com.assignment.ordering.dto.OrderResponse;
import com.assignment.ordering.dto.OrderStatusResponse;
import com.assignment.ordering.entity.Order;
import com.assignment.ordering.entity.OrderItem;
import com.assignment.ordering.repository.OrderRepository;
import com.assignment.ordering.service.OrderService;
import org.hibernate.sql.results.graph.collection.internal.BagInitializer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderQueueProducer orderQueueProducer;

    public OrderServiceImpl(OrderRepository orderRepository, OrderQueueProducer orderQueueProducer) {
        this.orderRepository = orderRepository;
        this.orderQueueProducer = orderQueueProducer;
    }

    @Override
    @Transactional
    public OrderResponse placeOrder(OrderRequest request) {
        Order order = new Order();
        order.setCustomerName(request.getCustomerName());
        order.setItems(request.getItems());
        order.getItems().forEach(item -> item.setOrder(order));
        order.setOrderTime(LocalDateTime.now());
        order.setStatus("PENDING");
        BigDecimal totalAmount = BigDecimal.ZERO;
        for(OrderItem item : order.getItems()){
            int quantity=  item.getQuantity();
            BigDecimal price = item.getPrice();
            totalAmount = totalAmount.add(price.multiply(BigDecimal.valueOf(quantity)));
        }
        order.setTotalAmount(totalAmount);
        Order saved = orderRepository.save(order);
        orderQueueProducer.sendOrder(saved.getId());
        return toResponse(saved);
    }

    @Override
    public Page<OrderResponse> getAllOrders(Pageable pageable) {
        return orderRepository.findAll(pageable).map(this::toResponse);
    }

    @Override
    public OrderStatusResponse getOrderStatus(Long id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
        return new OrderStatusResponse(order.getId(), order.getStatus());
    }

    @Override
    @Transactional
    public OrderStatusResponse updateStatus(Long id, String status) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        orderRepository.save(order);
        return new OrderStatusResponse(order.getId(), order.getStatus());
    }

    private OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getCustomerName(),
                order.getItems(),
                order.getTotalAmount(),
                order.getOrderTime(),
                order.getStatus()
        );
    }
}