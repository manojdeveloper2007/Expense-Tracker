package com.manoj.expensetracker.user.service;

import com.manoj.expensetracker.user.model.User;
import com.manoj.expensetracker.user.repo.UserRepo;
import org.apache.coyote.BadRequestException;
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

    public List<User> getUser() {
        return repo.findAll();
    }

    public User getUserById(Long id) throws BadRequestException {
        return repo.findById(id).orElseThrow(() -> new BadRequestException("User not exist"));
    }

    public boolean deleteUserById(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }

        return false;
    }

    public User updateuserById(Long id,User user) throws BadRequestException {
        User u = getUserById(id);
        u.setName(user.getName());
        u.setAge(user.getAge());
        u.setEmail(user.getEmail());
        u.setPhoneNumber(user.getPhoneNumber());

        int row = repo.updateUser(u.getName(),u.getAge(),u.getEmail(),u.getPhoneNumber(),id);

        if (row == 0) {
            throw new BadRequestException("Use not found to update");
        }

        return u;
    }


}
