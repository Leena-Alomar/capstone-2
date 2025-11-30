package com.example.capstone2.Service;

import com.example.capstone2.Model.Category;
import com.example.capstone2.Model.DonationEvent;
import com.example.capstone2.Repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getCategory(){
        return categoryRepository.findAll();
    }

    public void addCategory(Category category){

        categoryRepository.save(category);
    }

    public boolean updateCategory(Integer id ,Category category){
        Category oldCategory=categoryRepository.findCategoryById(id);

        if(oldCategory==null){
            throw new IllegalArgumentException("the category id is not found");
        }
        oldCategory.setName(category.getName());
        categoryRepository.save(oldCategory);
        return true;
    }

    public boolean deleteCategory(Integer id){
        Category category=categoryRepository.findCategoryById(id);
        if(category==null){
            throw new IllegalArgumentException("the category id is not found");
        }
        categoryRepository.delete(category);
        return true;
    }
}
