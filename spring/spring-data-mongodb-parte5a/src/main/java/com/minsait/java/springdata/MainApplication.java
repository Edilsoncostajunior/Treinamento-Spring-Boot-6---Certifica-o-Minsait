package com.minsait.java.springdata;

import com.minsait.java.springdata.entity.Customer;
import com.minsait.java.springdata.service.CustomerService;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class })
public class MainApplication {

    private final CustomerService customerService;

    public MainApplication(CustomerService customerService) {
        this.customerService = customerService;
    }

    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
    }

    @Bean
    public ApplicationRunner init() {
        return args -> {

            List<Customer> listaCustomer = customerService.findAllCustomers();
            System.out.println("Lista Customer count: " + listaCustomer.size());
            System.out.println("Lista Customer: " + listaCustomer.toString());

        };
    }

}
