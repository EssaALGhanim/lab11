package com.example.lab11.Controller;

import com.example.lab11.Api.ApiResponse;
import com.example.lab11.Model.Category;
import com.example.lab11.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/category")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllCategories() {
       return ResponseEntity.status(HttpStatus.OK.value()).body(categoryService.getAllCategories());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@RequestBody @Valid Category category, Errors errors){
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        categoryService.addCategory(category);
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(new ApiResponse("Category created successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Integer id, @RequestBody @Valid Category category, Errors errors){
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        categoryService.updateCategory(id, category);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Category updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Integer id){
        categoryService.deleteCategory(id);
        return ResponseEntity.status(HttpStatus.OK.value()).body(new ApiResponse("Category deleted successfully"));
    }

    @GetMapping("/get/category-by-name/{name}")
    public ResponseEntity<?> getCategoriesByName(@PathVariable String name){
        return ResponseEntity.status(HttpStatus.OK.value()).body(categoryService.getCategoriesByName(name));
    }






}
