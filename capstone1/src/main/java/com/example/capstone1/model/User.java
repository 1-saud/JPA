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
public class User {
    @Id
    @NotNull(message = "id must not be blank")
    private Integer id;

    @NotBlank(message = "username must not be blank")
    private String username;

    @NotBlank(message = "password must not be blank")
    @Size(min = 7, message = "password must be more than 6 characters")
    @Pattern(regexp = "^(?=.*[a-zA-Z])(?=.*\\d).+$",
            message = "password must contain letters and digits")
    private String password;

    @NotBlank(message = "email must not be blank")
    @Email(message = "email must be valid")
    private String email;

    @NotBlank(message = "role must not be blank")
    @Pattern(regexp = "^(Admin|Customer)$",
            message = "role must be either Admin or Customer")
    private String role;

    @NotNull(message = "balance must not be null")
    @Positive(message = "balance must be positive")
    private Double balance;


}
