package com.example.electric_billing.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;

@Component
public class JwtUtil {
    @Value("${jwt.secret}")
    private String secretKey;

    private SecretKey key;

    @PostConstruct
    public void init(){

        key = Keys.hmacShaKeyFor(secretKey.getBytes());
    }
    public String generateToken(String username, String role){
        return Jwts.builder()
        .subject(username)
        .claim("role", role)
        .issuedAt(new Date())
        .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))
        .signWith(key, Jwts.SIG.HS256)
        .compact();
    }

    public String extractUsername(String token){
        return getClaims(token).getSubject();
    }

    public String extractRole(String token){
        return getClaims(token).get("role", String.class);
    }

    private Claims getClaims(String token){
        return Jwts.parser()
        .verifyWith(key)
        .build()
        .parseSignedClaims(token)
        .getPayload();

    }


    //validate token
    public boolean validateToken(String token){
        try {
            extractUsername(token);
            return true;
        } catch (ExpiredJwtException e) {
            // TODO: handle exception
            System.out.println("Expired JWT Token");
        }catch(MalformedJwtException e){
            System.out.println("Invalid JWT Token");
        }catch(Exception e){
            System.out.println("Error JWT");
        }
        return false;

    }
}
