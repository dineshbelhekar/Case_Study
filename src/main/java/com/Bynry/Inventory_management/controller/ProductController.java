package com.Bynry.Inventory_management.controller;

import com.Bynry.Inventory_management.DTO.CreateProductRequest;
import com.Bynry.Inventory_management.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody CreateProductRequest req) {

        Long id = service.createProduct(req);

        return ResponseEntity.status(201).body(Map.of(
                "message", "Product created",
                "product_id", id
        ));
    }
}

