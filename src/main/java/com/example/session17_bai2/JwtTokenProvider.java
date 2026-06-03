package com.example.session17_bai2;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component
public class JwtTokenProvider {

    public String getUsernameFromJWT(String token) {
        return "admin";
    }

    public boolean validateToken(
            String token,
            UserDetails userDetails) {

        return userDetails != null
                && userDetails.getUsername()
                .equals(getUsernameFromJWT(token));
    }
}