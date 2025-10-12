package com.mateusz.workforce.workforce_management_api.security.service;

import com.mateusz.workforce.workforce_management_api.security.entity.Role;
import com.mateusz.workforce.workforce_management_api.security.entity.User;
import com.mateusz.workforce.workforce_management_api.security.repo.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.stream.Collectors;

/**
 * This service class acts as the bridge between your database (UserDao, RoleDao)
 * and Spring Security’s authentication system.
 *
 * It provides methods to:
 *  - find a user by username from the database,
 *  - convert your domain User into a Spring Security UserDetails object,
 *  - map roles from the database into authorities that Spring Security understands.
 *
 * Marked as a Spring-managed service component with @Service.
 */
@Service
public class UserServiceImpl implements UserService{
    // DAO responsible for fetching User entities from the database.
    private UserDao userDao;


    /**
     * Constructor-based dependency injection.
     * Spring automatically injects existing beans for UserDao and RoleDao.
     */
    @Autowired
    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;


    }
    @Override
    public User findByUserName(String userName) {
        return userDao.findByUserName(userName);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Try to find the user in the database.
        User user = userDao.findByUserName(username);

        // 2. If user not found, throw an exception that Spring Security handles internally.
        if (user == null) {
            throw new UsernameNotFoundException("Invalid username or password.");
        }
        // 3. Convert your custom User object to a Spring Security UserDetails object.
        //    Spring’s User class holds username, hashed password, and authorities.
        return  new org.springframework.security.core.userdetails.User(
                user.getUserName(), // username
                user.getPassword(), // hashed password from DB
                mapRolesToAuthorities(user.getRoles()) // list of GrantedAuthority (roles/permissions)
        );
    }

    // Converts your custom Role entities into GrantedAuthority objects that Spring Security understands.
    private Collection<? extends GrantedAuthority> mapRolesToAuthorities(Collection<Role> roles) {
        return  roles.stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toList());
    }
}
