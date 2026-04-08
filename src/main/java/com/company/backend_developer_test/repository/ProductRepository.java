package com.company.backend_developer_test.repository;

import com.company.backend_developer_test.Entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Page<Product> findByTitleContainingIgnoreCaseAndCategoryContainingIgnoreCase(
            String title, String category, Pageable pageable
    );
}