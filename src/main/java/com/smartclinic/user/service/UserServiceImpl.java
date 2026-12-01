package com.smartclinic.user.service;

import com.smartclinic.user.dto.request.CreateUserRequest;
import com.smartclinic.user.dto.response.UserResponse;
import com.smartclinic.user.entity.User;
import com.smartclinic.user.entity.UserRole;
import com.smartclinic.user.exception.EmailAlreadyExistsException;
import com.smartclinic.user.mapper.UserMapper;
import com.smartclinic.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse createUser(CreateUserRequest request) {

        String normalizedEmail = request.email()
                .trim()
                .toLowerCase();

        if (userRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new EmailAlreadyExistsException(normalizedEmail);
        }

        String encodedPassword = passwordEncoder.encode(
                request.password()
        );

        User user = new User(
                normalizedEmail,
                encodedPassword,
                request.firstName().trim(),
                request.lastName().trim(),
                UserRole.PATIENT
        );

        User savedUser = userRepository.save(user);

        return userMapper.toResponse(savedUser);
    }

}
