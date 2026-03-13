package com.minsait.java;

import java.util.List;

import com.minsait.java.entity.Customer;
import com.minsait.java.entity.Order;
import com.minsait.java.entity.Product;
import com.minsait.java.service.CustomerService;
import com.minsait.java.service.OrderService;
import com.minsait.java.service.ProductService;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.r2dbc.R2dbcAutoConfiguration;
import org.springframework.context.annotation.Bean;

@SpringBootApplication(exclude = {R2dbcAutoConfiguration.class})
public class MainApplication {

	private final OrderService orderService;
	private final ProductService productService;
	private final CustomerService customerService;

    public MainApplication(OrderService orderService,
    							ProductService productService,
    								CustomerService customerService) {
        this.orderService = orderService;
        this.productService = productService;
        this.customerService = customerService;
    }

    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
    }

    @Bean
    public ApplicationRunner init() {
        return args -> {
        	
        	Customer customer = new Customer();
        	customer.setCustomer_id(1102121l);
            customer.setEmail("teste_1102121@uteste.com");
            customerService.insert(customer);
            
            Product product = new Product();
            product.setProduct_id(1102121l);
            product.setProduct_name("Product 1102121");
            productService.insert(product);
        	
            Order order = new Order();
            order.setOrder_id(1102121l);
            order.setCustomer(customer);
            order.setOrder_date("2025-10-24");
            orderService.insert(order);
        	
            List<Order> orders = orderService.findAllOrders();
            System.out.println(orders.toString());

        };
    }
}
