package com.minsait.java.controller;

import com.minsait.java.entity.Customer;
import com.minsait.java.entity.Order;
import com.minsait.java.service.CustomerService;
import com.minsait.java.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/allOrders")
    public List<Order> findAllOrder() {

        List<Order> orders = orderService.findAllOrders();

        for(Order o : orders){
            System.out.println(o.getOrder_id());
            System.out.println(o.getOrder_date());
        }

        return orders;
    }
}
