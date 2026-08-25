package com.aks.ecomm.role;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RoleInitializerTest {

    @Mock
    private RoleRepository roleRepository;

    @InjectMocks
    private RoleInitializer roleInitializer;

    @Test
    void shouldSeedMissingRoles() {
        when(roleRepository.findByName(RoleInitializer.ROLE_ADMIN)).thenReturn(Optional.empty());
        when(roleRepository.findByName(RoleInitializer.ROLE_USER)).thenReturn(Optional.empty());

        roleInitializer.run();

        verify(roleRepository).save(roleWithName(RoleInitializer.ROLE_ADMIN));
        verify(roleRepository).save(roleWithName(RoleInitializer.ROLE_USER));
    }

    @Test
    void shouldSkipExistingRoles() {
        Role admin = new Role();
        admin.setId(1L);
        admin.setName(RoleInitializer.ROLE_ADMIN);

        Role user = new Role();
        user.setId(2L);
        user.setName(RoleInitializer.ROLE_USER);

        when(roleRepository.findByName(RoleInitializer.ROLE_ADMIN)).thenReturn(Optional.of(admin));
        when(roleRepository.findByName(RoleInitializer.ROLE_USER)).thenReturn(Optional.of(user));

        roleInitializer.run();

        verify(roleRepository, never()).save(any(Role.class));
    }

    private Role roleWithName(String name) {
        Role role = new Role();
        role.setName(name);
        return role;
    }
}
