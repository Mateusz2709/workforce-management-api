package com.mateusz.workforce.workforce_management_api.security;


import com.mateusz.workforce.workforce_management_api.security.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


// This class is detected automatically by Spring Boot because of the @Configuration annotation.
@Configuration
public class SecurityConfig {


    /**
     * === PASSWORD ENCODER BEAN ===
     *
     * This bean defines how user passwords are encrypted and verified.
     * - BCrypt is a secure, salted hashing algorithm — strong and recommended by Spring.
     * - Spring uses this encoder whenever you call passwordEncoder.encode() or passwordEncoder.matches().
     *
     * Registering it as a @Bean makes it available throughout the application context,
     * so other components (like DaoAuthenticationProvider) can inject and use it.
     */
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


/**
 * === DAO AUTHENTICATION PROVIDER BEAN ===
 *
 * This bean integrates the custom UserService (which implements UserDetailsService)
 * and the password encoder into Spring Security's authentication process.
 */
    @Bean
    DaoAuthenticationProvider authenticationProvider(UserService userService) {
        DaoAuthenticationProvider auth = new DaoAuthenticationProvider();

        // Provide Spring Security with user service (implements UserDetailsService)
        auth.setUserDetailsService(userService);

        // Provide the password encoder to compare raw vs hashed passwords
        auth.setPasswordEncoder(passwordEncoder());

        return auth;

    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        // Each line below defines which role is required for each HTTP method and endpoint.
        // hasRole("EMPLOYEE") means the logged-in user must have an authority "ROLE_EMPLOYEE".
        // Spring automatically adds the "ROLE_" prefix to role checks.
        http.authorizeHttpRequests(configurer ->
                configurer
                        // Employees can perform GET requests (read data)
                        .requestMatchers(HttpMethod.GET, "/api/employees").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.GET, "/api/employees/**").hasRole("EMPLOYEE")

                        // Managers can create or update employees
                        .requestMatchers(HttpMethod.POST, "/api/employees").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.PUT, "/api/employees").hasRole("MANAGER")

                        // Only admins can delete employees
                        .requestMatchers(HttpMethod.DELETE, "/api/employees/**").hasRole("ADMIN")

                        // Any other request must be authenticated (no anonymous access)
                        .anyRequest().authenticated()
        );


         // Enables HTTP Basic Authentication:
         // Credentials are sent via the "Authorization: Basic" header.
         // This is simple and stateless perfect for Postman or REST API testing.

        http.httpBasic(Customizer.withDefaults());


         // Disables CSRF protection.
         // CSRF (Cross-Site Request Forgery) is useful for browser-based form submissions,
         // but REST APIs especially stateless ones using Basic Auth or tokens usually disable it.

        http.csrf(csrf -> csrf.disable());


        // Build and return the configured filter chain.
        return http.build();
    }
}
