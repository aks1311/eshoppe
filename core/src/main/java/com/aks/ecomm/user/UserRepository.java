package com.aks.ecomm.user;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User, Long> {

  @Query("SELECT u FROM User u LEFT JOIN FETCH u.roles WHERE u.username = :username")
  Optional<User> findByUsername(@Param("username") String username);

  @Query("SELECT r.name FROM User u JOIN u.roles r WHERE u.id = :userid")
  List<String> getUserRoles(@Param("userid") long userId);

  @Query(
      "SELECT CASE WHEN COUNT(r) > 0 THEN true ELSE false END FROM User u JOIN u.roles r WHERE u.id"
          + " = :userid AND r.id = :roleid")
  boolean isUserRolePresent(@Param("userid") long userId, @Param("roleid") long roleId);
}
