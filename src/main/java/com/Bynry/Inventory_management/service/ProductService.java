package com.Bynry.Inventory_management.service;

import com.Bynry.Inventory_management.DTO.CreateProductRequest;
import com.Bynry.Inventory_management.entity.Inventory;
import com.Bynry.Inventory_management.entity.Product;
import com.Bynry.Inventory_management.repository.InventoryRepository;
import com.Bynry.Inventory_management.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private InventoryRepository inventoryRepo;

    @Transactional
    public Long createProduct(CreateProductRequest req) {

        //  Validation
        if (req.getName() == null || req.getSku() == null ||
                req.getPrice() == null || req.getWarehouseId() == null ||
                req.getInitialQuantity() == null) {
            throw new RuntimeException("Missing required fields");
        }

        if (req.getPrice().compareTo(BigDecimal.ZERO) < 0 ||
                req.getInitialQuantity() < 0) {
            throw new RuntimeException("Invalid values");
        }

        //  SKU uniqueness check
        productRepo.findBySku(req.getSku()).ifPresent(p -> {
            throw new RuntimeException("SKU already exists");
        });

        // Create Product
        Product product = new Product();
        product.setName(req.getName());
        product.setSku(req.getSku());
        product.setPrice(req.getPrice());

        productRepo.save(product);

        // Create Inventory
        Inventory inventory = new Inventory();
        inventory.setProductId(product.getId());
        inventory.setWarehouseId(req.getWarehouseId());
        inventory.setQuantity(req.getInitialQuantity());

        inventoryRepo.save(inventory);

        return product.getId();
    }
}


