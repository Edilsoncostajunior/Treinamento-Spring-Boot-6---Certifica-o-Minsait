package com.minsait.java.service;

import com.minsait.java.entity.Customer;
import com.minsait.java.entity.Order;
import com.minsait.java.repository.OrderJpaRepositoryImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = false)
public class OrderService {

    private final OrderJpaRepositoryImpl orderJpaRepositoryImpl;

    public OrderService(OrderJpaRepositoryImpl orderJpaRepositoryImpl) {
        this.orderJpaRepositoryImpl = orderJpaRepositoryImpl;
    }

    public List<Order> findAllOrders(){

        return orderJpaRepositoryImpl.findAllOrders();
    }
    
    public Order insert(Order order){

        return orderJpaRepositoryImpl.save(order);
    }

    public void deleteById(Long id) {
        orderJpaRepositoryImpl.deleteById(id);
    }
}
