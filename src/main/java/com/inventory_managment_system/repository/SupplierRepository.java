package com.inventory_managment_system.repository;

import com.inventory_managment_system.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {

    boolean existsByEmail(String email);

    Optional<Supplier> findByEmail(String email);
}
