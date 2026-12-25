package com.manoj.expensetracker.user.repo;

import com.manoj.expensetracker.user.model.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface UserRepo extends JpaRepository<User , Long> {
//    update user
    @Transactional
    @Modifying
    @Query("UPDATE User u SET u.name = :name ,u.age = :age , " +
            "u.email = :email,u.phoneNumber = :phoneNumber " +
            "WHERE u.user_id = :id")
    int updateUser(@Param("name") String name,
                          @Param("age") Integer age,
                          @Param("email") String email,
                          @Param("phoneNumber") String phoneNumber,
                          @Param("id") Long id);

}
