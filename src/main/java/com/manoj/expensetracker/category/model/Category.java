package com.manoj.expensetracker.category.model;


import jakarta.persistence.*;
import lombok.Data;

@Table(name = "category")
@Entity
@Data
public class Category {
    @Id
    @GeneratedValue
    private Long category_id;
    @Column(name = "category_name" , length = 20,nullable = false)
    private String categoryName;
}
