package com.example.capstone1.service;

import com.example.capstone1.model.Product;
import com.example.capstone1.repository.ProductRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Data
@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    public ArrayList<Product> getProducts() {
        List<Product> products = productRepository.findAll();
        return new ArrayList<>(products);
    }

    public void addProduct(Product product){
        productRepository.save(product);
    }

    public boolean updateProduct(Integer Id, Product product){
        Product oldProduct = productRepository.getById(Id);
        if (oldProduct == null){
            return false;
        }
        oldProduct.setName(product.getName());
        oldProduct.setPrice(product.getPrice());
        oldProduct.setCategoryId(product.getCategoryId());
        productRepository.save(oldProduct);
        return true;
    }

    public boolean deleteProduct(Integer Id){
        Product product = productRepository.getById(Id);
        if (product == null){
            return false;
        }
        productRepository.delete(product);
        return true;
    }

    public Product getProductById(String id){
        for (Product p : productRepository.findAll()){
            if (p.getId().equals(id)){
                return p;
            }
        }
        return null;
    }

    // endpoint ProductServes
    public ArrayList<Product> searchProductsByName(String name) {
        ArrayList<Product> result = new ArrayList<>();
        String search = name.toLowerCase();

        for (Product p : productRepository.findAll()) {
            if (p.getName().toLowerCase().contains(search)) {
                result.add(p);
            }
        }
        return result;
    }

    // change the price of a product
    public boolean changePrice(String productId, double newPrice) {
        if (newPrice <= 0) return false;

        Product p = getProductById(productId);
        if (p == null) return false;

        p.setPrice(newPrice);
        productRepository.save(p);
        return true;
    }

    // Discount
    public boolean applyDiscount(String productId, double percentage) {
        Product p = getProductById(productId);
        if (p == null) return false;
        double discount = p.getPrice() * (percentage / 100.0);
        double newPrice = p.getPrice() - discount;
        if (newPrice <= 0) return false;
        p.setPrice(newPrice);
        productRepository.save(p);
        return true;
    }
}