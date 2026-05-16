package com.example.frauddetection.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {

    // Strong Secret Key
    private final String SECRET =
            "myVeryStrongSecretKeyForJwtAuthentication123456789";

    // Generate JWT Token
    public String generateToken(
            String username
    ){

        return Jwts.builder()

                .setSubject(username)

                .setIssuedAt(
                        new Date()
                )

                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 1000 * 60 * 60
                        )
                )

                .signWith(
                        SignatureAlgorithm.HS256,
                        SECRET
                )

                .compact();
    }

    // Extract Username
    public String extractUsername(
            String token
    ){

        Claims claims =

                Jwts.parser()

                        .setSigningKey(SECRET)

                        .parseClaimsJws(token)

                        .getBody();

        return claims.getSubject();
    }

    // Validate Token
    public boolean validateToken(
            String token
    ){

        try{

            Jwts.parser()

                    .setSigningKey(SECRET)

                    .parseClaimsJws(token);

            return true;

        }catch(Exception e){

            return false;
        }
    }
}