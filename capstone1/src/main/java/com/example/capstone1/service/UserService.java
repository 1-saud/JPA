package com.example.capstone1.service;

import com.example.capstone1.model.MerchantStock;
import com.example.capstone1.model.Product;
import com.example.capstone1.model.User;
import com.example.capstone1.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;

@Data
@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ProductService productService;
    private final MerchantStockService stockService;

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public void addUser(User user) {
        userRepository.save(user);
    }

    public boolean updateUser(Integer Id, User user) {
        User oldUser = userRepository.getById(Id);
        if (oldUser == null) {
            return false;
        }

        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setBalance(user.getBalance());

        userRepository.save(oldUser);
        return true;
    }

    public boolean deleteUser(Integer Id) {
        User user = userRepository.getById(Id);
        if (user == null) {
            return false;
        }
        userRepository.delete(user);
        return true;
    }

    public User getUserById(Integer Id) {
        return userRepository.getById(Id);
    }

    // BUY PRODUCT
    public boolean buyProduct(Integer userId, String productId, String merchantId) {

        User user = getUserById(userId);
        if (user == null) return false;
        Product product = productService.getProductById(productId);
        if (product == null) return false;
        MerchantStock stock = stockService.get(productId, merchantId);
        if (stock == null) return false;
        if (stock.getStock() <= 0) return false;
        if (user.getBalance() < product.getPrice()) return false;

        user.setBalance(user.getBalance() - product.getPrice());
        stock.setStock(stock.getStock() - 1);

        userRepository.save(user);
        return true;
    }

    // REFUND
    public boolean refund(Integer userId, String productId, String merchantId) {
        User user = getUserById(userId);
        if (user == null) return false;

        Product product = productService.getProductById(productId);
        if (product == null) return false;

        MerchantStock stock = stockService.get(productId, merchantId);
        if (stock == null) return false;

        user.setBalance(user.getBalance() + product.getPrice());
        stock.setStock(stock.getStock() + 1);

        userRepository.save(user);
        return true;
    }

    // TRANSFER
    public boolean transfer(Integer fromUserId, Integer toUserId, double amount) {
        User from = getUserById(fromUserId);
        User to = getUserById(toUserId);
        if (from == null || to == null) return false;
        if (amount <= 0) return false;
        if (from.getBalance() < amount) return false;
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        userRepository.save(from);
        userRepository.save(to);
        return true;
    }
}
