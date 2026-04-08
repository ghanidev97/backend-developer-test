package com.company.backend_developer_test.controller;


import com.company.backend_developer_test.Entity.Product;
import com.company.backend_developer_test.dto.ProductRequest;
import com.company.backend_developer_test.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public Page<Product> getAllProducts(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit
    ) {
        return productService.getAll(search, category, page, limit);
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getById(id);
    }

    @PostMapping
    public Product createProduct(@Valid @RequestBody ProductRequest request,
                                 Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new IllegalArgumentException("unauthorized");
        }
        return productService.create(request, authentication.getName());
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @Valid @RequestBody ProductRequest request,
                                 Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new IllegalArgumentException("unauthorized");
        }
        return productService.update(id, request, authentication.getName());
    }

    @DeleteMapping("/{id}")
    public java.util.Map<String, String> deleteProduct(@PathVariable Long id,
                                                       Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new IllegalArgumentException("unauthorized");
        }
        productService.delete(id);
        return java.util.Map.of("message", "product deleted successfully");
    }
}
