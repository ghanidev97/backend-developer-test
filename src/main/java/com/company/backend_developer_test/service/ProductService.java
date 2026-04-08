package com.company.backend_developer_test.service;


import com.company.backend_developer_test.Entity.Product;
import com.company.backend_developer_test.Entity.User;
import com.company.backend_developer_test.dto.ProductRequest;
import com.company.backend_developer_test.exception.ResourceNotFoundException;
import com.company.backend_developer_test.repository.ProductRepository;
import com.company.backend_developer_test.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public Page<Product> getAll(String search, String category, int page, int limit) {
        Pageable pageable = PageRequest.of(page - 1, limit, Sort.by("id").descending());

        String keyword = search == null ? "" : search;
        String cat = category == null ? "" : category;

        return productRepository.findByTitleContainingIgnoreCaseAndCategoryContainingIgnoreCase(
                keyword, cat, pageable
        );
    }

    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("product not found"));
    }

    public Product create(ProductRequest request, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("user not found"));

        Product product = Product.builder()
                .title(request.getTitle())
                .price(request.getPrice())
                .description(request.getDescription())
                .category(request.getCategory())
                .images(request.getImages())
                .createdBy(user.getUsername())
                .createdById(String.valueOf(user.getId()))
                .updatedBy(user.getUsername())
                .updatedById(String.valueOf(user.getId()))
                .build();

        return productRepository.save(product);
    }

    public Product update(Long id, ProductRequest request, String username) {
        Product product = getById(id);

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("user not found"));

        product.setTitle(request.getTitle());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        product.setCategory(request.getCategory());
        product.setImages(request.getImages());
        product.setUpdatedBy(user.getUsername());
        product.setUpdatedById(String.valueOf(user.getId()));

        return productRepository.save(product);
    }

    public void delete(Long id) {
        Product product = getById(id);
        productRepository.delete(product);
    }
}
