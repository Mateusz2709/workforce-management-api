package com.mateusz.workforce.workforce_management_api.security.repo;

import com.mateusz.workforce.workforce_management_api.security.entity.User;

public interface UserDao {
    User findByUserName(String userName);
}
