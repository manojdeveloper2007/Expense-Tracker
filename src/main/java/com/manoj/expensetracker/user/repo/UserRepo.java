package com.manoj.expensetracker.user.repo;

import com.manoj.expensetracker.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface UserRepo extends JpaRepository<User , Long> {

}
