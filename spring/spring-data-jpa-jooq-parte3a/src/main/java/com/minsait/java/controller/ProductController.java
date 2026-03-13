package com.minsait.java.controller;

import com.minsait.java.entity.Product;
import com.minsait.java.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/allProducts")
    public List<Product> findAllProducts() {

        return productService.findAllProducts();
    }
}
