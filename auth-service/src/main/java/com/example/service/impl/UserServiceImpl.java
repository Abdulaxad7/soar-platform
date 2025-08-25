package com.example.service.impl;

import com.example.dto.request_dto.RegisterRequestDTO;
import com.example.dto.response_dto.RegisterResponseDTO;
import com.example.dto.response_dto.UserResponseDTO;
import com.example.entity.User;
import com.example.entity.UserPrincipal;
import com.example.handlers.exceptions.UserNotFoundException;
import com.example.mapper.UserMapper;
import com.example.repository.UserRepository;
import com.example.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public RegisterResponseDTO createUser(RegisterRequestDTO registerRequestDTO) {
        User user = userRepository.save(userMapper.toUser(registerRequestDTO));
        return userMapper.toRegisterResponseDTO(user);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsUserByEmail(String email) {
        return userRepository.existsUserByEmail(email);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponseDTO getUserProfile(Authentication authentication) {
        UserPrincipal userDetails = (UserPrincipal) authentication.getPrincipal();

        Optional<User> byUsername = userRepository.findByUsername(userDetails.getUsername());

        if (byUsername.isPresent()) {
            User user = byUsername.get();
            return userMapper.toResponseDTO(user);
        }
        throw new UserNotFoundException("User not found");
    }

    @Override
    @Transactional
    public void updateUserProfile(String firstName, String lastName, String username) {
        userRepository.updateUserPersonalInfo(firstName, lastName, username);
    }
}
