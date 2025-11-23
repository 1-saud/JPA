package com.example.capstone1.service;

import com.example.capstone1.model.Merchant;
import com.example.capstone1.repository.MerchantRepository;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Data
@Service
@RequiredArgsConstructor
public class MerchantService {

    private final MerchantRepository merchantRepository;

    public List<Merchant> getMerchants() {
        return merchantRepository.findAll();
    }

    public void addMerchant(Merchant merchant){
        merchantRepository.save(merchant);
    }

    public boolean updateMerchant(Integer Id , Merchant merchant){
        Merchant oldMerchant = merchantRepository.getById(Id);
        if (oldMerchant == null){
            return false;
        }

        oldMerchant.setName(merchant.getName());
        merchantRepository.save(oldMerchant);
        return true;
    }

    public boolean deleteMerchant(Integer Id){
        Merchant merchant = merchantRepository.getById(Id);
        if (merchant == null){
            return false;
        }
        merchantRepository.delete(merchant);
        return true;
    }
}