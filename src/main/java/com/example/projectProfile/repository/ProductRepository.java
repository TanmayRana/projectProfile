package com.example.projectProfile.repository;

import com.example.projectProfile.entity.Product;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Override
    @EntityGraph(attributePaths = "customer")
    Optional<Product> findById(Long id);

    @Override
    @EntityGraph(attributePaths = "customer")
    List<Product> findAll();

    @EntityGraph(attributePaths = "customer")
    List<Product> findByCustomerId(Long customerId);

    List<Product> findByCustomerEmail(String customerEmail);

    Optional<Product> findBySku(String sku);

    List<Product> findByStatus(Product.ProductStatus status);

    boolean existsBySku(String sku);

    boolean existsBySkuAndIdNot(String sku, Long id);
}
