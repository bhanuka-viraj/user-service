package com.ijse.user_service.service.impl;

import com.ijse.user_service.dto.UserRequestDTO;
import com.ijse.user_service.dto.UserResponseDTO;
import com.ijse.user_service.exception.ResourceNotFoundException;
import com.ijse.user_service.exception.UserAlreadyExistsException;
import com.ijse.user_service.model.User;
import com.ijse.user_service.repository.UserRepository;
import com.ijse.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public UserResponseDTO createUser(UserRequestDTO requestDTO) {
        if (userRepository.existsByEmail(requestDTO.email())) {
            throw new UserAlreadyExistsException("User with email " + requestDTO.email() + " already exists");
        }

        User user = User.builder()
                .name(requestDTO.name())
                .email(requestDTO.email())
                .role(requestDTO.role())
                .build();

        User savedUser = userRepository.save(user);
        return UserResponseDTO.fromEntity(savedUser);
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserResponseDTO::fromEntity)
                .toList();
    }

    @Override
    public UserResponseDTO getUserById(Long id) {
        return userRepository.findById(id)
                .map(UserResponseDTO::fromEntity)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    @Override
    public UserResponseDTO getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .map(UserResponseDTO::fromEntity)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
    }

    @Override
    @Transactional
    public UserResponseDTO updateUser(Long id, UserRequestDTO requestDTO) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        if (userRepository.existsByEmailAndIdNot(requestDTO.email(), id)) {
            throw new UserAlreadyExistsException("Email " + requestDTO.email() + " is already in use by another user");
        }

        user.setName(requestDTO.name());
        user.setEmail(requestDTO.email());
        user.setRole(requestDTO.role());

        User updatedUser = userRepository.save(user);
        return UserResponseDTO.fromEntity(updatedUser);
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }
}
