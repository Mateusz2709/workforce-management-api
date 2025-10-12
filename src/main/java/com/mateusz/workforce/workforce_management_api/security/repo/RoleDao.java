package com.mateusz.workforce.workforce_management_api.security.repo;

import com.mateusz.workforce.workforce_management_api.security.entity.Role;

public interface RoleDao {
    public Role findRoleByName(String roleName);
}
