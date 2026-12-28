package com.shopcart.serviceIMPL;

import com.shopcart.entity.User;
import com.shopcart.repository.UserRepository;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        if ("blocked".equals(user.getStatus())) {
            throw new DisabledException("Your account has been blocked.");
        }

        String role = "Admin".equals(user.getUsername()) ? "ROLE_ADMIN" : "ROLE_CUSTOMER";

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(role.replace("ROLE_", ""))
                .build();
    }
}