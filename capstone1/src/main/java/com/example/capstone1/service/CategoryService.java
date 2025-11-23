package com.example.capstone1.service;

import com.example.capstone1.model.Category;
import com.example.capstone1.repository.CategoryRepository;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Data
@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategory(){
        return categoryRepository.findAll();
    }

    public void AddCategory(Category category){
        categoryRepository.save(category);
    }

    public boolean updateCategory(Integer Id ,Category category) {
        Category oldCategory = categoryRepository.getById(Id);
        if (oldCategory == null){
            return false;
        }
        oldCategory.setName(category.getName());
        categoryRepository.save(oldCategory);
        return true;
    }

    public Boolean deleteCategory(Integer Id){
        Category category = categoryRepository.getById(Id);
        if (category == null){
            return false;
        }
        categoryRepository.delete(category);
        return true;
    }


}
