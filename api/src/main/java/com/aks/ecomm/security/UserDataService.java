package com.aks.ecomm.security;

import com.aks.ecomm.user.UserRepository;
import java.util.HashSet;
import java.util.Set;
import javax.sql.DataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class UserDataService {

  @Bean
  public UserDetailsService userDetailsService(
      UserRepository userRepository, DataSource dataSource) {
    return username -> {
      com.aks.ecomm.user.User user =
          userRepository
              .findByUsername(username)
              .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
      Set<GrantedAuthority> authorities = new HashSet<>();
      userRepository
          .getUserRoles(user.getId())
          .forEach(
              roleName -> {
                authorities.add(
                    new SimpleGrantedAuthority(
                        roleName.startsWith("ROLE_") ? roleName : "ROLE_" + roleName));
              });
      return org.springframework.security.core.userdetails.User.withUsername(user.getUsername())
          .password(user.getPassword())
          .authorities(authorities)
          .build();
    };
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }
}
