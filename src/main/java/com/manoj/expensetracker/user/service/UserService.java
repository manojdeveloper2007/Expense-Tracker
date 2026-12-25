package com.manoj.expensetracker.user.service;

import com.manoj.expensetracker.user.model.User;
import com.manoj.expensetracker.user.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepo repo;

    @Autowired
    public UserService(UserRepo repo) {
        this.repo = repo;
    }

    public List<User> createUserAll(List<User> user) throws RuntimeException {
        try {
            return repo.saveAll(user);
        } catch (Exception e) {
            throw new RuntimeException("User cannot save");
        }
    }

    public User createUser(User user) throws RuntimeException {
        try {
            return repo.save(user);
        } catch (Exception e) {
            throw new RuntimeException("User cannot save");
        }
    }
}
