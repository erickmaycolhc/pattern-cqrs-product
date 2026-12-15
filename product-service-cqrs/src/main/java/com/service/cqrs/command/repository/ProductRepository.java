package com.service.cqrs.command.repository;

import com.service.cqrs.command.data.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}
