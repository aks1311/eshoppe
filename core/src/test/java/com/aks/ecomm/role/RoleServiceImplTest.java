package com.aks.ecomm.role;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.aks.ecomm.ResourceNotFoundException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RoleServiceImplTest {

    @Mock
    private RoleRepository roleRepository;

    @InjectMocks
    private RoleServiceImpl roleService;

    private Role role;

    @BeforeEach
    void setUp() {
        role = new Role();
        role.setId(1L);
        role.setName("ADMIN");
    }

    @Test
    void shouldGetAllRoles() {
        Role role2 = new Role();
        role2.setId(2L);
        role2.setName("USER");

        when(roleRepository.findAll()).thenReturn(List.of(role, role2));

        Iterable<Role> result = roleService.getAllRoles();

        assertNotNull(result);
        assertEquals(2, ((List<?>) result).size());
        verify(roleRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenNoRolesExist() {
        when(roleRepository.findAll()).thenReturn(List.of());

        Iterable<Role> result = roleService.getAllRoles();

        assertNotNull(result);
        assertTrue(((List<?>) result).isEmpty());
        verify(roleRepository, times(1)).findAll();
    }

    @Test
    void shouldGetRoleById() {
        when(roleRepository.findById(1L)).thenReturn(Optional.of(role));

        Role result = roleService.getRoleById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("ADMIN", result.getName());
        verify(roleRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenRoleNotFoundById() {
        when(roleRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> roleService.getRoleById(99L));

        assertEquals("Role not found with id 99", exception.getMessage());
        verify(roleRepository, times(1)).findById(99L);
    }

    @Test
    void shouldCreateRole() {
        Role newRole = new Role();
        newRole.setName("MODERATOR");

        Role savedRole = new Role();
        savedRole.setId(3L);
        savedRole.setName("MODERATOR");

        when(roleRepository.save(any(Role.class))).thenReturn(savedRole);

        Role result = roleService.createRole(newRole);

        assertNotNull(result);
        assertEquals(3L, result.getId());
        assertEquals("MODERATOR", result.getName());
        verify(roleRepository, times(1)).save(newRole);
    }

    @Test
    void shouldUpdateRole() {
        Role updatedRole = new Role();
        updatedRole.setName("SUPER_ADMIN");

        Role savedRole = new Role();
        savedRole.setId(1L);
        savedRole.setName("SUPER_ADMIN");

        when(roleRepository.save(any(Role.class))).thenReturn(savedRole);

        Role result = roleService.updateRole(1L, updatedRole);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("SUPER_ADMIN", result.getName());
        verify(roleRepository, times(1)).save(updatedRole);
    }

    @Test
    void shouldDeleteRole() {
        when(roleRepository.findById(1L)).thenReturn(Optional.of(role));

        Role result = roleService.deleteRole(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("ADMIN", result.getName());
        verify(roleRepository, times(1)).findById(1L);
        verify(roleRepository, times(1)).deleteById(1L);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentRole() {
        when(roleRepository.findById(99L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> roleService.deleteRole(99L));

        assertEquals("No role found with this id 99", exception.getMessage());
        verify(roleRepository, times(1)).findById(99L);
        verify(roleRepository, never()).deleteById(anyLong());
    }
}
