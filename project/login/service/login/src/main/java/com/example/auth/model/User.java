package com.example.auth.model;

import lombok.Data;

@Data
public class User {  
    private Long id;
    private String username;
    private String passwordHash;
    private String email;
}
