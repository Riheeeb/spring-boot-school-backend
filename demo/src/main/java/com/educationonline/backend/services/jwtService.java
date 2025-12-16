package com.educationonline.backend.services;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.educationonline.backend.entities.users;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Service
public class jwtService {

    private final String SECRET_KEY = "graduation2026WebappForEducationOnlineASFinalProjectwithSecretKeyof256BITs";
    private final long Expiration_TIME = 1000L * 60 * 60 * 24; 

    public String generatToken(users user){
        Map<String, Object> claims = new HashMap<>();
        claims.put("accountType", user.getAccountType());
        claims.put("userId", user.getId_user());
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(user.getEmail())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + Expiration_TIME))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }

    // Extract email from token
    public String extractEmail(String token){
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }



}
