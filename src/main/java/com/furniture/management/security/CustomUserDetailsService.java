package com.furniture.management.security;

import com.furniture.management.entity.User;
import com.furniture.management.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private static final Logger logger = LoggerFactory.getLogger(CustomUserDetailsService.class);

    @Autowired
    private UserService userService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        logger.debug("Loading user by username: {}", username);
        
        // Original implementation with database call
        User user = userService.getByUsername(username);
        logger.debug("User found: {}", (user != null ? user.getUsername() : "null"));
        
        if (user == null) {
            logger.debug("User not found with username: {}", username);
            throw new UsernameNotFoundException("User not found with username: " + username);
        }

        logger.debug("User roles: {}", (user.getRoles() != null ? user.getRoles().size() : "0"));
        
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        if (user.getRoles() != null) {
            authorities = user.getRoles().stream()
                .map(role -> {
                    logger.debug("Role found: {}", role.getRoleName());
                    return new SimpleGrantedAuthority("ROLE_" + role.getRoleName());
                })
                .collect(Collectors.toList());
        } else {
            // If no roles found, add a default role
            logger.debug("No roles found for user: {}", username);
            authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
        }

        logger.debug("Authorities: {}", authorities.size());
        
        return new org.springframework.security.core.userdetails.User(
            user.getUsername(),
            user.getPassword(),
            authorities
        );
    }
}
