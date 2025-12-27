

package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

@Service
public class UserService {

  @Autowired
  private UserRepo userRepo;

  public User addUser(User user) {
    return userRepo.save(user);
  }

  public List<User> getAllUsers() {
    return userRepo.findAll();
  }

  public Optional<User> getUserById(Long id) {
    return userRepo.findById(id);
  }

  public User updateUser(Long id, User user) {
    user.setId(id);
    return userRepo.save(user);
  }

  // ✅ Pagination
  public Page<User> getUsersWithPagination(int page, int size) {
    Pageable pageable = PageRequest.of(page, size, Sort.by("id"));
    return userRepo.findAll(pageable);
  }

  public List<User> getUsersByRole(String role) {
    return userRepo.findByRole(role);
  }

  public Optional<User> getUserByEmail(String email) {
    return userRepo.findByEmail(email);
  }
}

