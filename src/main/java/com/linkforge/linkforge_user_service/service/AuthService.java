package com.linkforge.linkforge_user_service.service;

import com.linkforge.linkforge_user_service.dto.request.RegisterRequest;
import com.linkforge.linkforge_user_service.dto.response.RegisterResponse;
import com.linkforge.linkforge_user_service.dto.response.UserResponse;
import com.linkforge.linkforge_user_service.entity.User;
import com.linkforge.linkforge_user_service.enums.AccountStatus;
import com.linkforge.linkforge_user_service.enums.Role;
import com.linkforge.linkforge_user_service.exception.EmailAlreadyExistsException;
import com.linkforge.linkforge_user_service.exception.PasswordMismatchException;
import com.linkforge.linkforge_user_service.exception.ResourceNotFoundException;
import com.linkforge.linkforge_user_service.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.UUID;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,PasswordEncoder passwordEncoder){
          this.userRepository = userRepository;
          this.passwordEncoder = passwordEncoder;
    }


    @Transactional
public RegisterResponse register(RegisterRequest request){

        String normalizedEmail = request.email().trim().toLowerCase(Locale.ROOT);
        if(userRepository.existsByEmailIgnoreCase(normalizedEmail)){
            throw new EmailAlreadyExistsException("An account with this email already exists");
        }

        if(!request.password().equals(request.confirmPassword())){
            throw new PasswordMismatchException("Password and confirm password do not match");
        }

        int passwordBytes = request.password().getBytes(StandardCharsets.UTF_8).length;
        if (passwordBytes>72){
            throw new IllegalArgumentException("Password exceeds the supported length");
        }

            User user = new User();
             user.setFullName(request.fullName().trim());
             user.setEmail(normalizedEmail);
             user.setPasswordHash(passwordEncoder.encode(request.password()));
             user.setRole(Role.USER);
             user.setAccountStatus(AccountStatus.PENDING_VERIFICATION);
             user.setEmailVerified(false);


        User savedUser = userRepository.save(user);

    return new RegisterResponse(savedUser.getId(),
            savedUser.getFullName(),
            savedUser.getEmail(),
            savedUser.getAccountStatus(),
            savedUser.isEmailVerified(),
            savedUser.getCreatedAt(),
            "Registration successful. Please verify your email."
            );
}

@Transactional(readOnly = true)
public UserResponse getUserById(UUID userId){
User user = userRepository.findById(userId).orElseThrow(()->
        new ResourceNotFoundException("User not found with ID:- "+userId));
return new UserResponse(
        user.getId(),
        user.getFullName(),
        user.getEmail(),
        user.getRole(),
        user.getAccountStatus(),
        user.isEmailVerified(),
        user.getCreatedAt(),
        user.getUpdatedAt()
);
}
}
