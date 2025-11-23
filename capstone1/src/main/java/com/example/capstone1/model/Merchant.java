package com.example.capstone1.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Merchant {

    @Id
    @NotNull(message = "id must not be empty")
    private Integer id;

    @NotBlank(message = "name must not be empty")
    @Size(min = 4 , message = "name must be more than 3 characters")
    private String name;

}
