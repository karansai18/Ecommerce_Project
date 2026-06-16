package com.example.securitydemo.service;

import com.example.securitydemo.payload.AuthenticationResult;
import com.example.securitydemo.payload.UserResponse;
import com.example.securitydemo.Security.Jwt.request.LoginRequest;
import com.example.securitydemo.Security.Jwt.request.SignupRequest;
import com.example.securitydemo.Security.Jwt.Response.MessageResponse;
import com.example.securitydemo.Security.Jwt.Response.UserInfoResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

public interface AuthService {

    AuthenticationResult login(LoginRequest loginRequest);

    ResponseEntity<MessageResponse> register(SignupRequest signUpRequest);

    UserInfoResponse getCurrentUserDetails(Authentication authentication);

    ResponseCookie logoutUser();

    UserResponse getAllSellers(Pageable pageable);
}
