package com.Bynry.Inventory_management.repository;

import com.Bynry.Inventory_management.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
}

