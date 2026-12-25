package com.manoj.expensetracker.expense.model;

import com.manoj.expensetracker.category.model.Category;
import com.manoj.expensetracker.user.model.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Table(name = "expenses")
@Entity
@Data
public class Expense {
    @Id
    @GeneratedValue
    private Long expenseId;

    @Column(name = "title" , nullable = false,columnDefinition = "text")
    private String title;

    @Column(name = "amount",nullable = false,precision = 12,scale = 2)
    @DecimalMin(value = "0.01" , message = "Amount must be positive")
    private BigDecimal amount;

    @ManyToOne
    @JoinColumn(name = "category_id" , nullable = false)
    private Category category;

    @ManyToOne
    @JoinColumn(name = "user_id" , nullable = false)
    private User user;


    @Column(name = "created_at" , nullable = false)
    private LocalDate createdAt;

    @PrePersist
    public void initializeCreatedAt() {
        if (this.createdAt == null) {
            createdAt = LocalDate.now();
        }
    }
}
