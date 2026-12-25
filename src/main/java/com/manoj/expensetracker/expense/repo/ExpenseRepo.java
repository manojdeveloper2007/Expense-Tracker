package com.manoj.expensetracker.expense.repo;

import com.manoj.expensetracker.expense.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExpenseRepo extends JpaRepository<Expense , Long> {
//    all expense between these dates
    List<Expense> findByCreatedAtBetween(LocalDate start , LocalDate end);

//    total expense based on user id
    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.user.user_id = :id")
    List<BigDecimal> totalExpenseAmount(@Param("id") Long id);

//    total sum of expense based on user id and category
    @Query("SELECT SUM(e.amount) FROM Expense e " +
            "WHERE e.user.user_id = :userId AND e.category.category_id = :categoryId")
    List<BigDecimal> totalExpenseAmountByCategory(
            @Param("userId") Long userId ,
            @Param("categoryId") Long categoryId);

}
