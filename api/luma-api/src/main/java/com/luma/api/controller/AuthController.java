
package com.luma.api.controller;

import com.luma.api.config.JwtUtil;
import com.luma.api.entity.User;
import com.luma.api.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        // Mencari user berdasarkan email
        User user = userRepository.findByEmail(request.getEmail())
                .orElse(null);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Email atau password salah");
        }

        String storedPassword = user.getPassword();
        String inputPassword = request.getPassword();

        boolean passwordValid;

        // Memeriksa apakah password sudah menggunakan BCrypt
        boolean isBCrypt =
                storedPassword.startsWith("$2a$")
                || storedPassword.startsWith("$2b$")
                || storedPassword.startsWith("$2y$");

        if (isBCrypt) {

            // Verifikasi password BCrypt
            passwordValid = passwordEncoder.matches(
                    inputPassword,
                    storedPassword
            );

        } else {

            // Verifikasi password lama (plain text)
            passwordValid = inputPassword.equals(storedPassword);

            // Migrasi otomatis ke BCrypt
            if (passwordValid) {
                user.setPassword(
                        passwordEncoder.encode(inputPassword)
                );

                userRepository.save(user);
            }
        }

        if (!passwordValid) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Email atau password salah");
        }

        // Membuat UserDetails untuk JWT
        UserDetails userDetails =
                org.springframework.security.core.userdetails.User
                        .withUsername(user.getEmail())
                        .password(user.getPassword())
                        .authorities("USER")
                        .build();

        // Generate JWT
        String token = jwtUtil.generateToken(userDetails);

        return ResponseEntity.ok(
                new LoginResponse(
                        "Login berhasil",
                        token,
                        "Bearer"
                )
        );
    }

    // REQUEST LOGIN
    public static class LoginRequest {

        private String email;
        private String password;

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }

    // RESPONSE LOGIN
    public static class LoginResponse {

        private String message;
        private String token;
        private String tokenType;

        public LoginResponse(
                String message,
                String token,
                String tokenType) {

            this.message = message;
            this.token = token;
            this.tokenType = tokenType;
        }

        public String getMessage() {
            return message;
        }

        public String getToken() {
            return token;
        }

        public String getTokenType() {
            return tokenType;
        }
    }
}
