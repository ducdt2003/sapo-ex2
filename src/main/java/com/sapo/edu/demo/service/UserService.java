package com.sapo.edu.demo.service;

import com.sapo.edu.demo.dto.request.UserRequest;
import com.sapo.edu.demo.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse register(UserRequest request) throws Exception;
    UserResponse login(String phone) throws Exception;
    List<UserResponse> getAllUsers();
}
