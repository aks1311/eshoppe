package com.aks.ecomm.user;

import com.aks.ecomm.role.Role;

public interface UserService {

    Iterable<User> getAllUsers();

    User getUserById(long id);

    User createUser(User user);

    User updateUser(long id, User user);

    User deleteUser(long id);

    User addRoleToUser(long userId, Role role);

    User removeRoleFromUser(long userId, long roleId);
}
