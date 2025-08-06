package com.example.lab11.Service;

import com.example.lab11.Api.ApiException;
import com.example.lab11.Model.Category;
import com.example.lab11.Repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@RequiredArgsConstructor
@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public void addCategory(Category category) {
        categoryRepository.save(category);
    }

    public void updateCategory(Integer id, Category category){
        Category oldCategory = categoryRepository.findCategoriesById(id);
        if (oldCategory == null) {
            throw new ApiException("Category not found");
        }
        oldCategory.setName(category.getName());
        categoryRepository.save(oldCategory);
    }

    public void deleteCategory(Integer id) {
        Category oldCategory = categoryRepository.findCategoriesById(id);
        if (oldCategory == null) {
            throw new ApiException("Category not found");
        }
        categoryRepository.delete(oldCategory);
    }

    public List<Category> getCategoriesByName(String name){
        List<Category> categories = categoryRepository.findCategoriesByName(name);
        if (categories == null) {
            throw new ApiException("Category not found");
        }
        return categories;
    }


}
