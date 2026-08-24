package com.aks.ecomm.api;

import com.aks.ecomm.role.Role;
import com.aks.ecomm.role.RoleService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping("/api/admin/role")
    public Iterable<Role> getRoles() {
        return roleService.getAllRoles();
    }

    @GetMapping("/api/admin/role/{id}")
    public Role getRole(@PathVariable long id) {
        return roleService.getRoleById(id);
    }

    @PostMapping("/api/admin/role")
    public Role createRole(@Valid @RequestBody Role role) {
        return roleService.createRole(role);
    }

    @PutMapping("/api/admin/role/{id}")
    public Role updateRole(@PathVariable long id, @Valid @RequestBody Role role) {
        return roleService.updateRole(id, role);
    }

    @DeleteMapping("/api/admin/role/{id}")
    public Role deleteRole(@PathVariable long id) {
        return roleService.deleteRole(id);
    }
}
