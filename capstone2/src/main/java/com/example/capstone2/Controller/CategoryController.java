package com.example.capstone2.Controller;

import com.example.capstone2.API.ApiResponse;
import com.example.capstone2.Model.Category;
import com.example.capstone2.Model.DonationEvent;
import com.example.capstone2.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/category")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/get")
    public ResponseEntity<?> getCategory(){

        return ResponseEntity.status(200).body(categoryService.getCategory());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@RequestBody @Valid Category category, Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
            categoryService.addCategory(category);
            return ResponseEntity.status(200).body(new ApiResponse("the category is added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Integer id, @RequestBody @Valid Category category,Errors errors){
        if(errors.hasErrors()){
            String message=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        try{
            boolean isUpdated= categoryService.updateCategory(id,category);
            if(isUpdated){
                return ResponseEntity.status(200).body(new ApiResponse("the category is updated successfully"));
            }else{
                return ResponseEntity.status(400).body(new ApiResponse("the category is not found"));
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Integer id){
        try{
            boolean isDeleted= categoryService.deleteCategory(id);
            if(isDeleted){
                return ResponseEntity.status(200).body(new ApiResponse("the category is deleted successfully"));
            }else{
                return ResponseEntity.status(400).body(new ApiResponse("the category is not found"));
            }

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }
}
