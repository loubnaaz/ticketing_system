package com.ensak.ticketing_system.security;

import com.ensak.ticketing_system.Entities.Users;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service

public class JwtService {
    @Value("${security.jwt.secret-key}")
    private String secretKey; // //If someone tries to fake a badge → the system detects it

    @Value("${security.jwt.expiration-time}")
    private long jwtExpiration; //“Badges are valid for X minutes” (configurable)

    //Door scanner reads: “Who are you?”
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }
    //Give  anything written on the badge
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    //“Create a badge, even if we don’t add extra info yet”
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        if (userDetails instanceof Users user) {

            claims.put("role", user.getRole().name());

            claims.put("userId", user.getId());
        }
        return generateToken(claims, userDetails);
    }

    public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails)
    {
        return buildToken(extraClaims, userDetails, jwtExpiration);
    }

    public long getExpirationTime() {
        return jwtExpiration;
    }

    //builds the badge
    private String buildToken(
            Map<String, Object> extraClaims,
            UserDetails userDetails,
            long expiration
    ) {
        return Jwts
                .builder()
                //“This person is: ADMIN / USER / AGENT”
                .setClaims(extraClaims)
                //“This badge belongs to..
                .setSubject(userDetails.getUsername())
                //“Created at: now”
                .setIssuedAt(new Date(System.currentTimeMillis()))
                //“badge is Valid for 1 hour”
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                //The badge is stamped with the secret seal
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                //Returns token
                .compact();
    }
    //Is this badge really for this person security token check
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);

        //=>if isTokenValid and isTokenExpired are both true access granted, Otherwise access denied
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }
    //checks the date on the badge
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }
    //Decode Badge :verifies the signature and reads all info inside the badge
    private Claims extractAllClaims(String token) {
        return Jwts
                .parserBuilder()
                .setSigningKey(getSignInKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    //Key Generator
    private Key getSignInKey() {
        //The vault gives a proper cryptographic key, not just a simple string
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
