package com.example.capstone1.Controller;

import com.example.capstone1.API.ApiResponse;
import com.example.capstone1.model.Product;
import com.example.capstone1.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@Valid
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/ecommerce/productservice")
public class ProductController {

    private final ProductService productService;
    @GetMapping("/get")
    public ResponseEntity<?> getAllProducts() {
        return ResponseEntity.status(200).body(productService.getProducts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody @Valid Product product, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        productService.addProduct(product);
        return ResponseEntity.status(200).body("Product added");
    }



    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Integer Id, @RequestBody @Valid Product product, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated = productService.updateProduct(Id, product);
        if (!isUpdated) {
            return ResponseEntity.status(400).body("not found");
        }
        return ResponseEntity.status(200).body("updated");
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Integer Id) {
        boolean isDeleted = productService.deleteProduct(Id);
        if (!isDeleted) {
            return ResponseEntity.status(400).body("not found");
        }
        return ResponseEntity.status(200).body("deleted");
    }




    // Change price
    @PutMapping("/change-price/{productId}/{newPrice}")
    public ResponseEntity<?> changePrice(@PathVariable String productId,@PathVariable double newPrice) {
        boolean success = productService.changePrice(productId, newPrice);
        if (!success) {
            return ResponseEntity.status(400).body(new ApiResponse("failed"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("price updated"));
    }


    //  discount
    @PutMapping("/discount/{productId}/{percentage}")
    public ResponseEntity<?> applyDiscount(@PathVariable String productId,@PathVariable double percentage) {
        boolean success = productService.applyDiscount(productId, percentage);
        if (!success) {
            return ResponseEntity.status(400).body(new ApiResponse("failed"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("discount applied"));
    }
}
