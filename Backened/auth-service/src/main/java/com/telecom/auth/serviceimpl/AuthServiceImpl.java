package com.telecom.auth.serviceimpl;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.telecom.auth.dto.ForgotPasswordRequest;
import com.telecom.auth.dto.LoginRequest;
import com.telecom.auth.dto.LoginResponse;
import com.telecom.auth.dto.RegisterRequest;
import com.telecom.auth.entity.User;
import com.telecom.auth.repository.UserRepository;
import com.telecom.auth.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    public AuthServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public String register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email already registered";
        }

        if (userRepository.existsByMobileNumber(request.getMobileNumber())) {
            return "Mobile number already registered";
        }

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setMobileNumber(request.getMobileNumber());
        user.setPassword(request.getPassword());
        user.setSecurityQuestion(request.getSecurityQuestion());
        user.setSecurityAnswer(request.getSecurityAnswer());
        user.setAccountStatus("ACTIVE");

        userRepository.save(user);

        return "Registration successful";
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        Optional<User> optionalUser = userRepository.findByEmail(request.getUsername());

        if (optionalUser.isEmpty()) {
            optionalUser = userRepository.findByMobileNumber(request.getUsername());
        }

        if (optionalUser.isEmpty()) {
            return new LoginResponse(null, null, null, null, "Invalid email/mobile number");
        }

        User user = optionalUser.get();

        if (!user.getPassword().equals(request.getPassword())) {
            return new LoginResponse(null, null, null, null, "Invalid password");
        }

        return new LoginResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getMobileNumber(),
                "Login successful"
        );
    }

    @Override
    public String forgotPassword(ForgotPasswordRequest request) {

        Optional<User> optionalUser = userRepository.findByMobileNumber(request.getMobileNumber());

        if (optionalUser.isEmpty()) {
            return "Mobile number not found";
        }

        User user = optionalUser.get();

        if (!user.getSecurityAnswer().equalsIgnoreCase(request.getSecurityAnswer())) {
            return "Security answer is incorrect";
        }

        user.setPassword(request.getNewPassword());
        userRepository.save(user);

        return "Password reset successful";
    }
}