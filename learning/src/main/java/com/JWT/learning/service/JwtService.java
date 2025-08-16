package com.JWT.learning.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureAlgorithm;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {
    /**
     - 256bit randomly generated key
     - Though it should be stored in env or key manager we are sake for learning taking
        here directly.
    * */
    public static final String SECRET = "TfBtpekP0vTjvOdHpHTBe1ujFTIeUYUN";

    public String extractUsername(String token){
        return extractClaim(token, Claims::getSubject); //passing method here
    }

    public Date extractExpiration(String token){
        return extractClaim(token, Claims::getExpiration);
    }

    private Boolean isTokenExpired(String token){
        return extractExpiration(token).before(new Date());
    }

    public Boolean validateToken(String token, UserDetails userDetails){
        final String username = extractUsername(token);
        return(username.equals(userDetails.getUsername())  && !isTokenExpired(token));
    }

    private String createToken(Map<String, Object> claims, String username){
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*1))
                .signWith(getSignKey(), SignatureAlgorithm.HS256).compact();
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimResolver){
        final Claims claims = extractAllClaims(token);
        return claimResolver.apply(claims); //functional interface
    }


/**
 if you are confused with claims then it is nothing but the data decoded
  If your JWT payload (once decoded) is:
  {
    "sub": "user123",
    "role": "admin",
    "exp": 1700000000
  }
  Then calling extractAllClaims(token) would return a Claims object with all this data, and you can extract individual claims like:

  Claims claims = extractAllClaims(token);
  String subject = claims.getSubject(); // "user123"
  String role = claims.get("role", String.class); // "admin"
  Date expiration = claims.getExpiration(); // Mon Jul 15 20:53:20 UTC 2025
 * **/
    private Claims extractAllClaims(String token){
        return Jwts
                .parser() // it returns the builder. What is builder? Builder let's you do chaining like here we done.
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // it will check if weather the token was created with my key
    private Key getSignKey(){
        byte[] keyBytes = Decoders.BASE64.decode(SECRET);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
