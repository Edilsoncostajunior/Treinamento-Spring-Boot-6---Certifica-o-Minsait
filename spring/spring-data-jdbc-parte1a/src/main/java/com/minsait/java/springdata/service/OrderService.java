package com.minsait.java.springdata.service;

import com.minsait.java.springdata.entity.Order;
import com.minsait.java.springdata.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> findAllOrders(){

        return (List<Order>) orderRepository.findAll();
    }
}
