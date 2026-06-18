package com.telecom.auth.service;

import com.telecom.auth.dto.ForgotPasswordRequest;
import com.telecom.auth.dto.LoginRequest;
import com.telecom.auth.dto.LoginResponse;
import com.telecom.auth.dto.RegisterRequest;

public interface AuthService {

    String register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    String forgotPassword(ForgotPasswordRequest request);
}