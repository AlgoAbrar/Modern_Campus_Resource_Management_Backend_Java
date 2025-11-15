package com.campus.cms.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String userId;
    private String password;
}
