package com.mateusz.workforce.workforce_management_api.security.service;

import com.mateusz.workforce.workforce_management_api.security.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {
    public User findByUserName(String userName);
}
