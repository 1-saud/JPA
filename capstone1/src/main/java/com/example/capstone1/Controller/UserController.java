package com.example.capstone1.Controller;

import com.example.capstone1.API.ApiResponse;
import com.example.capstone1.model.User;
import com.example.capstone1.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
@Valid
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/ecommerce/userservice")
public class UserController {
    private final UserService userService;
    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body("User added");
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer Id,@RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        boolean isUpdated = userService.updateUser(Id, user);
        if (!isUpdated) {
            return ResponseEntity.status(400).body("User not found");
        }
        return ResponseEntity.status(200).body("User updated");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer Id) {
        boolean isDeleted = userService.deleteUser(Id);
        if (!isDeleted) {
            return ResponseEntity.status(400).body("User not found");
        }
        return ResponseEntity.status(200).body("User deleted");
    }

    // BUY
    @PostMapping("/buy/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> buyProduct(@PathVariable Integer userId,@PathVariable String productId, @PathVariable
    String merchantId) {
        boolean success = userService.buyProduct(userId, productId, merchantId);
        if (!success) {
            return ResponseEntity.status(400).body(new ApiResponse("failed"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("completed"));
    }

    // BALANCE
    @GetMapping("/balance/{userId}")
    public ResponseEntity<?> getBalance(@PathVariable Integer userId) {
        User user = userService.getUserById(userId);
        if (user == null) {
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
        return ResponseEntity.status(200).body(user.getBalance());
    }

    // REFUND
    @PostMapping("/refund/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> refund(@PathVariable Integer userId, @PathVariable String productId, @PathVariable
    String merchantId) {
        boolean success = userService.refund(userId, productId, merchantId);
        if (!success) {
            return ResponseEntity.status(400).body(new ApiResponse("failed"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("refund completed"));
    }

    // TRANSFER
    @PostMapping("/transfer/{fromUserId}/{toUserId}/{amount}")
    public ResponseEntity<?> transfer(@PathVariable Integer fromUserId, @PathVariable Integer toUserId,
                                      @PathVariable double amount) {
        boolean success = userService.transfer(fromUserId, toUserId, amount);
        if (!success) {
            return ResponseEntity.status(400).body(new ApiResponse("failed"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("transfer completed"));
    }

}
