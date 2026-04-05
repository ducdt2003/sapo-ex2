package com.sapo.edu.demo.dto.request;

import lombok.Data;

@Data
public class UserRequest {
    private String name;
    private String phone;
    private String birthDate;
}