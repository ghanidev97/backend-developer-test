package com.company.backend_developer_test.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductRequest {

    @NotBlank(message = "title is required")
    private String title;

    @NotNull(message = "price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "price must be greater than 0")
    private BigDecimal price;

    private String description;

    @NotBlank(message = "category is required")
    private String category;

    @NotNull(message = "images is required")
    @Size(min = 1, message = "images must contain at least 1 item")
    private List<String> images;
}