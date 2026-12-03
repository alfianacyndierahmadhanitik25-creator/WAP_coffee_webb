
package com.luma.api.service;

import com.luma.api.entity.User;
import com.luma.api.repository.UserRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // READ: Mengambil semua user
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // READ: Mengambil user berdasarkan ID
    public Optional<User> getUserById(Integer id) {
        return userRepository.findById(id);
    }

    // CREATE: Menambahkan user baru
    public User createUser(User user) {
        return userRepository.save(user);
    }

    // UPDATE: Mengubah data user
    public User updateUser(Integer id, User userDetails) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User tidak ditemukan"));

        existingUser.setName(userDetails.getName());
        existingUser.setEmail(userDetails.getEmail());

        // Password hanya diubah jika dikirim
        if (userDetails.getPassword() != null
                && !userDetails.getPassword().isBlank()) {
            existingUser.setPassword(userDetails.getPassword());
        }

        existingUser.setPhone(userDetails.getPhone());

        return userRepository.save(existingUser);
    }

    // DELETE: Menghapus user
    public void deleteUser(Integer id) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User tidak ditemukan"));

        userRepository.delete(existingUser);
    }
}
