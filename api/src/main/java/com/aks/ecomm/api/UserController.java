package com.aks.ecomm.api;

import com.aks.ecomm.user.User;
import com.aks.ecomm.user.UserService;
import jakarta.validation.Valid;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/api/admin/user")
    public Iterable<User> getUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/api/admin/user/{id}")
    public User getUser(@PathVariable long id) {
        return userService.getUserById(id);
    }

    @PostMapping("/api/admin/user")
    public User createUser(@Valid @RequestBody User user) {
        if (!user.getPassword().isEmpty()) {
            String hashedPassword = passwordEncoder.encode(user.getPassword());
            user.setPassword(hashedPassword);
        }
        return userService.createUser(user);
    }

    @PutMapping("/api/admin/user/{id}")
    public User updateUser(@PathVariable long id, @Valid @RequestBody User user) {
        if (!user.getPassword().isEmpty()) {
            String hashedPassword = passwordEncoder.encode(user.getPassword());
            user.setPassword(hashedPassword);
        }
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/api/admin/user/{id}")
    public User deleteUser(@PathVariable long id) {
        return userService.deleteUser(id);
    }
}
