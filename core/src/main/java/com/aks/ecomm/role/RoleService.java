package com.aks.ecomm.role;

public interface RoleService {

    Iterable<Role> getAllRoles();

    Role getRoleById(long id);

    Role createRole(Role role);

    Role updateRole(long id, Role role);

    Role deleteRole(long id);
}
