package com.minsait.java.springdata;

import com.minsait.java.springdata.entity.Customer;
import com.minsait.java.springdata.entity.Order;
import com.minsait.java.springdata.service.CustomerService;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.r2dbc.R2dbcAutoConfiguration;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication(exclude = {R2dbcAutoConfiguration.class})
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

            List<Customer> listaCustomer = customerService.findAllCustomer();
            System.out.println("Lista Customer count: " + listaCustomer.size());
            System.out.println("Lista Customer: " + listaCustomer.toString());

			/*
			 * Customer customer = new Customer(); customer.setCustomer_id(11002L);
			 * customer.setEmail("teste_11002@uteste.com"); customer =
			 * customerService.save(customer); System.out.println("Valor inserido: " +
			 * customer.toString());
			 * 
			 * customerService.insert(customer);
			 * 
			 * customer = customerService.findByCustomerId(11000L);
			 * System.out.println("Valor pesquisado: " + customer.toString());
			 */
        };
    }
}
