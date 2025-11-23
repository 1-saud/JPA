package com.example.capstone1.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity

    public class Category {
        @Id
        @NotNull(message = "id must not be null")
        private Integer id;

        @NotBlank(message = "name must not be empty")
        @Size(min = 4 , message = "name length must be more than 3 ")
        private String name;

}
