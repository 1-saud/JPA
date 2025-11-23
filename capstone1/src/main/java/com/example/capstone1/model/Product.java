package com.example.capstone1.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Product {
    @Id
    @NotNull(message = "id must not be empty")
    private Integer id;

    @NotBlank(message = "name must not be empty")
    @Size(min = 4, message = "name must be more than 3 characters long")
    private String name;

    @NotNull(message = "price must not be null")
    @Positive(message = "price must be positive")
    private Double price;

    @NotBlank(message = "categoryId must not be empty")
    private String categoryId;
}
