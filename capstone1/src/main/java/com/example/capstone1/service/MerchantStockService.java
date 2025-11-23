package com.example.capstone1.service;

import com.example.capstone1.model.MerchantStock;
import com.example.capstone1.repository.MerchantStockRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Data
@Service
@RequiredArgsConstructor
public class MerchantStockService {

    private final MerchantStockRepository merchantStockRepository;
    private final ProductService productService;
    private final MerchantService merchantService;

    public List<MerchantStock> getMerchantStocks() {
        return merchantStockRepository.findAll();
    }

    public void addMerchantStock(MerchantStock merchantStock){
        merchantStockRepository.save(merchantStock);
    }

    public boolean updateMerchantStock(Integer Id , MerchantStock merchantStock){
        MerchantStock oldStock = merchantStockRepository.getById(Id);
        if (oldStock == null){
            return false;
        }

        oldStock.setProductid(merchantStock.getProductid());
        oldStock.setMerchantid(merchantStock.getMerchantid());
        oldStock.setStock(merchantStock.getStock());

        merchantStockRepository.save(oldStock);
        return true;
    }

    public boolean deleteMerchantStock(Integer Id){
        MerchantStock stock = merchantStockRepository.getById(Id);
        if (stock == null){
            return false;
        }
        merchantStockRepository.delete(stock);
        return true;
    }

    // سؤال 12
    public MerchantStock get(String productId, String merchantId){
        List<MerchantStock> stocks = merchantStockRepository.findAll();

        for (MerchantStock s : stocks){
            if (s.getProductid().equals(productId) && s.getMerchantid().equals(merchantId)){
                return s;
            }
        }
        return null;
    }

    public boolean addMoreStock(String productId , String merchantId, int amount) {
        MerchantStock stock = get(productId, merchantId);
        if (stock == null) return false;
        if (amount <= 0) return false;
        stock.setStock(stock.getStock() + amount);
        merchantStockRepository.save(stock);
        return true;
    }
}