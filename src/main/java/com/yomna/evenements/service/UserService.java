package com.yomna.evenements.service;

import com.yomna.evenements.entities.Role;
import com.yomna.evenements.entities.User;

public interface UserService {
    void deleteAllUsers();
    void deleteAllRoles();
    User saveUser(User user);
    User findUserByUsername(String username);
    Role addRole(Role role);
    User addRoleToUser(String username, String rolename);
}