package com.example.jpa.service;

import com.example.jpa.mode.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.function.Function;

@Service
public class JwtService {
    private final String secretKey = "0ad84b5e1c0aeb0889b0831e2ccce1548e56a2c4c85880ff21f92d5a9517f4e5";

    public String generateToken(User user) {
        String token = Jwts.builder().subject(user.getUsername())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 3600 * 24 * 1000))
                .signWith(getSiningKey()).compact();
        return token;
    }

    public String extractUserName(String token) {
        return extractClaim(token, Claims::getSubject);

    }

    public Boolean isValid(String token, UserDetails user) {
        String userName = extractUserName(token);
//        Boolean status = !isExpired(token);
//        Boolean valid = userName.equals(user.getUsername()) && status;
//        System.out.println(status);
//         System.out.println("validity" + valid);
        return userName.equals(user.getUsername()) && !isExpired(token);

    }

    private Boolean isExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());


    }

    public <T> T extractClaim(String token, Function<Claims, T> resolver) {
        final Claims claims = getAllClaims(token);
        return resolver.apply(claims);
    }

    private SecretKey getSiningKey() {
        byte[] keybyte = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keybyte);
    }

    private Claims getAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSiningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

}
