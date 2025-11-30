package com.example.capstone2.Repository;

import com.example.capstone2.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Integer> {
    Category findCategoryById(Integer id);

    Category existsCategoriesById(Integer id);

}
