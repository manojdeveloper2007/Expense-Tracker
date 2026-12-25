package com.manoj.expensetracker.category.repo;

import com.manoj.expensetracker.category.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepo extends JpaRepository<Category , Long> {

}
