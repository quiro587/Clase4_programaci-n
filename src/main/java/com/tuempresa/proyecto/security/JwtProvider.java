package com.tuempresa.proyecto.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import java.util.Date;

@Component
public class JwtProvider {
    private final String SECRET_KEY = "ESTA_ES_UNA_CLAVE_MUY_LARGA_PARA_EL_ALGORITMO_HS256_DE_256_BITS";
    private final int EXPIRATION_TIME = 86400000; 

    public String generateToken(Authentication auth) {
        UserDetails userPrincipal = (UserDetails) auth.getPrincipal(); 
        return Jwts.builder()
                .setSubject(userPrincipal.getUsername()) 
                .setIssuedAt(new Date()) 
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) 
                .signWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()))
                .compact(); 
    }
}