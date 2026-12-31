package com.example.usermanagement.service;

import com.example.usermanagement.exception.UserNotFoundException;
import com.example.usermanagement.model.User;
import com.example.usermanagement.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    private final UserRepository repository;
    public UserService(UserRepository repository) { this.repository = repository; }

    public List<User> findAll() { return repository.findAll(); }
    public User findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }
    public User create(User user) { return repository.save(user); }
    public User update(Long id, User input) {
        User existing = findById(id);
        existing.setName(input.getName());
        existing.setEmail(input.getEmail());
        return repository.save(existing);
    }
    public void delete(Long id) { repository.delete(findById(id)); }
}
