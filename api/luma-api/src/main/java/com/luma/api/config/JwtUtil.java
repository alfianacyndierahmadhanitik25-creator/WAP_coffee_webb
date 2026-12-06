//Membuat JWT berdasarkan email pengguna.
// Menentukan masa berlaku token selama 10 jam.
// Membaca email dari JWT.
// Memvalidasi token dan masa berlakunya.

package com.luma.api.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.function.Function;

@Component
public class JwtUtil {

    // Secret key untuk menandatangani JWT
    private static final String SECRET_KEY =
            "bHVtYWFwaXNlY3JldGtleWZvcmx1bWFjb2ZmZWVhcGk=";

    // Mengambil secret key
    private SecretKey getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    // Mengambil email dari token
    public String extractEmail(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // Mengambil tanggal kedaluwarsa token
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    // Mengambil claim dari token
    public <T> T extractClaim(
            String token,
            Function<Claims, T> claimsResolver) {

        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    // Mengambil semua informasi dalam token
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // Memeriksa apakah token sudah kedaluwarsa
    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    // Membuat JWT berdasarkan email pengguna
    public String generateToken(UserDetails userDetails) {

        return Jwts.builder()
                .subject(userDetails.getUsername())
                .issuedAt(new Date())
                .expiration(
                        new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)
                )
                .signWith(getSigningKey())
                .compact();
    }

    // Memvalidasi token
    public Boolean validateToken(
            String token,
            UserDetails userDetails) {

        final String email = extractEmail(token);

        return email.equals(userDetails.getUsername())
                && !isTokenExpired(token);
    }
}
