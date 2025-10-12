package com.mateusz.workforce.workforce_management_api.security.repo;

import com.mateusz.workforce.workforce_management_api.security.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

@Repository
public class UserDaoImpl implements UserDao {

    // The EntityManager handles all interactions with the database.
    // It allows creating queries, managing transactions, and performing CRUD operations on entities.
    private EntityManager entityManager;

    // Constructor-based dependency injection.
    // Spring automatically injects an EntityManager instance configured for the database.
    public UserDaoImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }


    // Finds a User entity in the database by its username.
    // This method is used by the service layer (UserServiceImpl) during authentication.
    // It returns the user only if the username exists AND the account is enabled.
    @Override
    public User findByUserName(String userName) {

        // --- Create a JPQL query ---
        // JPQL (Java Persistence Query Language)
        // "User" refers to the entity class, not the table name.
        // The query means: "Select a User entity where the username matches and the account is enabled"
        TypedQuery<User> theQuery = entityManager.createQuery("from User where userName = :uName" +
                " and enabled = true", User.class);

        // Bind the parameter, in order to prevent SQL injection
        theQuery.setParameter("uName", userName);

        User theUser = null;

        try {
            // Execute the query and expect exactly one result.
            // If no user is found, getSingleResult() throws an exception.
            theUser = theQuery.getSingleResult();
        } catch (Exception e) {
            // If user is not found (or another exception occurs),
            // we return null so the calling service can handle it.
            theUser = null;
        }
        return theUser;

    }
}
