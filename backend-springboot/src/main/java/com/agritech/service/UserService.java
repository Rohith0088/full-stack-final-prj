package com.agritech.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Service;

import com.agritech.dto.UpdateProfileRequest;
import com.agritech.dto.UserProfileDTO;
import com.agritech.entity.User;
import com.agritech.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserProfileDTO getUserProfile(String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return convertToDTO(user);
    }

    public UserProfileDTO updateUserProfile(String userId, UpdateProfileRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (request.getFullName() != null) {
            user.setFullName(request.getFullName());
        }
        if (request.getPhone() != null) {
            user.setPhone(request.getPhone());
        }
        if (request.getAvatarUrl() != null) {
            user.setAvatarUrl(request.getAvatarUrl());
        }
        if (request.getAge() != null) {
            user.setAge(request.getAge());
        }
        if (request.getCity() != null) {
            user.setCity(request.getCity());
        }
        if (request.getArea() != null) {
            user.setArea(request.getArea());
        }

        user.setUpdatedAt(LocalDateTime.now());
        return convertToDTO(userRepository.save(user));
    }

    public List<UserProfileDTO> getAllUsers() {
        return userRepository.findAll().stream().map(this::convertToDTO).toList();
    }

    public List<UserProfileDTO> getFarmers() {
        return userRepository.findAll().stream()
                .filter(user -> "farmer".equalsIgnoreCase(user.getRole()))
                .map(this::convertToDTO)
                .toList();
    }

    public void confirmUserEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setEmailConfirmed(Boolean.TRUE);
        userRepository.save(user);
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    private UserProfileDTO convertToDTO(User user) {
        UserProfileDTO dto = new UserProfileDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setFullName(user.getFullName());
        dto.setPhone(user.getPhone());
        dto.setAge(user.getAge());
        dto.setCity(user.getCity());
        dto.setArea(user.getArea());
        dto.setRole(user.getRole());
        dto.setAvatarUrl(user.getAvatarUrl());
        dto.setCreatedAt(user.getCreatedAt() == null ? null : user.getCreatedAt().format(formatter));
        dto.setUpdatedAt(user.getUpdatedAt() == null ? null : user.getUpdatedAt().format(formatter));
        return dto;
    }
}
