package com.aks.ecomm;

import com.aks.ecomm.role.Role;
import com.aks.ecomm.role.RoleRepository;
import com.aks.ecomm.user.User;
import com.aks.ecomm.user.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionTemplate;

@Component
public class UserInitializer implements CommandLineRunner {

  private final UserRepository userRepository;
  private final RoleRepository roleRepository;
  private final PasswordEncoder passwordEncoder;
  private final JdbcTemplate jdbcTemplate;
  private final TransactionTemplate transactionTemplate;

  public UserInitializer(
      UserRepository userRepository,
      RoleRepository roleRepository,
      PasswordEncoder passwordEncoder,
      JdbcTemplate jdbcTemplate,
      TransactionTemplate transactionTemplate) {
    this.userRepository = userRepository;
    this.roleRepository = roleRepository;
    this.passwordEncoder = passwordEncoder;
    this.jdbcTemplate = jdbcTemplate;
    this.transactionTemplate = transactionTemplate;
  }

  @Override
  public void run(String... args) {
    transactionTemplate.executeWithoutResult(
        status -> {
          ensureUser("tom", "tom@example.com", "tom123", "ROLE_ADMIN");
          ensureUser("jerry", "jerry@example.com", "jerry123", "ROLE_USER");
        });
  }

  private void ensureUser(String username, String email, String rawPassword, String roleName) {
    Role role =
        roleRepository
            .findByName(roleName)
            .orElseThrow(() -> new RuntimeException("Role not found: " + roleName));
    User user =
        userRepository
            .findByUsername(username)
            .orElseGet(
                () -> {
                  User newUser = new User();
                  newUser.setUsername(username);
                  newUser.setEmail(email);
                  newUser.setPassword(passwordEncoder.encode(rawPassword));
                  return userRepository.save(newUser);
                });
    if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
      user.setPassword(passwordEncoder.encode(rawPassword));
      userRepository.save(user);
    }
    Integer count =
        jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM users_roles WHERE users_id = ? AND roles_id = ?",
            Integer.class,
            user.getId(),
            role.getId());
    if (count == null || count == 0) {
      jdbcTemplate.update(
          "INSERT INTO users_roles (users_id, roles_id) VALUES (?, ?)", user.getId(), role.getId());
    }
  }
}
