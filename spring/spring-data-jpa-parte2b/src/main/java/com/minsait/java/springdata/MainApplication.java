package com.minsait.java.springdata;

import com.minsait.java.springdata.entity.Customer;
import com.minsait.java.springdata.entity.Order;
import com.minsait.java.springdata.entity.Product;
import com.minsait.java.springdata.service.CustomerService;
import com.minsait.java.springdata.service.OrderService;
import com.minsait.java.springdata.service.ProductService;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.r2dbc.R2dbcAutoConfiguration;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication(exclude = {R2dbcAutoConfiguration.class})
public class MainApplication {

    private final CustomerService customerService;
    private final OrderService orderService;
    private final ProductService productService;

    public MainApplication(CustomerService customerService, OrderService orderService, ProductService productService) {
        this.customerService = customerService;
        this.orderService = orderService;
        this.productService = productService;
    }

    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
    }

    @Bean
    public ApplicationRunner init() {
        return args -> {

            List<Customer> listaCustomer = customerService.findAllCustomer();
            System.out.println("Lista Customer count: " + listaCustomer.size());
            System.out.println("Lista Customer: " + listaCustomer.toString());

            listaCustomer.forEach(x ->{
                if(x.getCustomer_id() > 15000000)
                    customerService.deleteById(x.getCustomer_id());
            });

            List<Product> listaProduct = productService.findAllProducts();
            System.out.println("Lista Product count: " + listaProduct.size());
            System.out.println("Lista Product: " + listaProduct.toString());

            List<Order> listaOrder = orderService.findAllOrders();
            System.out.println("Lista Order count: " + listaOrder.size());
            System.out.println("Lista Order: " + listaOrder.toString());

            listaProduct.forEach(x ->{
                System.out.println("Procedure: " + productService.procedureAtualizaProduct(x.getProduct_id().intValue(),Float.MIN_VALUE));
            });


        };
    }
}
