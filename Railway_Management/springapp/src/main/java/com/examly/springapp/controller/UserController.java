
package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

  @Autowired
  private UserService userService;

  // Add User
  @PostMapping
  public ResponseEntity<User> addUser(@RequestBody User user) {
    return new ResponseEntity<>(userService.addUser(user), HttpStatus.CREATED);
  }

  // ✅ Day8 – Get All Users (LIST, NOT PAGE)
  @GetMapping
  public ResponseEntity<List<User>> getAllUsers() {
    return ResponseEntity.ok(userService.getAllUsers());
  }

  // Get User By Id
  @GetMapping("/{id}")
  public ResponseEntity<User> getUserById(@PathVariable Long id) {
    return userService.getUserById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.ok(new User()));
  }

  // Update User
  @PutMapping("/{id}")
  public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
    return ResponseEntity.ok(userService.updateUser(id, user));
  }

  // ✅ Day9 – Pagination
  @GetMapping("/page/{page}/{size}")
  public ResponseEntity<Page<User>> getUsersWithPagination(
      @PathVariable int page,
      @PathVariable int size) {

    return ResponseEntity.ok(userService.getUsersWithPagination(page, size));
  }

  // Day12 – Role
  @GetMapping("/role/{role}")
  public ResponseEntity<?> getUsersByRole(@PathVariable String role) {
    List<User> users = userService.getUsersByRole(role);

    if (users.isEmpty()) {
      return ResponseEntity
          .status(HttpStatus.NOT_FOUND)
          .body("No users found with role: " + role);
    }
    return ResponseEntity.ok(users);
  }

  // Day12 – Email
@GetMapping("/email/{email}")
public ResponseEntity<?> getUserByEmail(@PathVariable String email) {

  Optional<User> userOpt = userService.getUserByEmail(email);

  if (userOpt.isPresent()) {
    return ResponseEntity.ok(userOpt.get());
  }

  return ResponseEntity
      .status(HttpStatus.NOT_FOUND)
      .body("User not found with email: " + email);
}

}

