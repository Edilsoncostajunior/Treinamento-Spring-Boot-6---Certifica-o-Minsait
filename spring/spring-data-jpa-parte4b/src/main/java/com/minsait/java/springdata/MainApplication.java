package com.minsait.java.springdata;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.r2dbc.R2dbcAutoConfiguration;
import org.springframework.context.annotation.Bean;

import com.minsait.java.springdata.service.GeralService;

@SpringBootApplication(exclude = {R2dbcAutoConfiguration.class})
public class MainApplication {

    private final GeralService geralService;

    public MainApplication(GeralService geralService) {
        this.geralService = geralService;
    }

    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
    }

    @Bean
    public ApplicationRunner init() {
        return args -> {

			/*
			 * List<Customer> listaCustomer = customerService.findAllCustomer();
			 * System.out.println("Lista Customer count: " + listaCustomer.size());
			 * System.out.println("Lista Customer: " + listaCustomer.toString());
			 * 
			 * listaCustomer.forEach(x ->{ if(x.getCustomer_id() > 15000)
			 * customerService.deleteById(x.getCustomer_id()); });
			 * 
			 * List<Product> listaProduct = productService.findAllProducts();
			 * System.out.println("Lista Product count: " + listaProduct.size());
			 * System.out.println("Lista Product: " + listaProduct.toString());
			 * 
			 * List<Order> listaOrder = orderService.findAllOrders();
			 * System.out.println("Lista Order count: " + listaOrder.size());
			 * System.out.println("Lista Order: " + listaOrder.toString());
			 * 
			 * listaProduct.forEach(x ->{ System.out.println("Procedure: " +
			 * productService.procedureAtualizaProduct(x.getProduct_id().intValue(),Float.
			 * MIN_VALUE)); });
			 */

        	//geralService.propagationRequired();
        	//geralService.propagationRequiresNew();
        	geralService.propagationMandatory();
        	//geralService.propagationSupports();
        	//geralService.propagationNotSupports();
        	//geralService.propagationNested();

        };
    }
}
