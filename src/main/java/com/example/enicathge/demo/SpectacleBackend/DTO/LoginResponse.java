package com.example.enicathge.demo.SpectacleBackend.DTO;

import com.example.enicathge.demo.SpectacleBackend.Models.Client;

public class LoginResponse {
    private Client user;
    private String token;

    public LoginResponse(Client user, String token) {
        this.user = user;
        this.token = token;
    }

    public Client getUser() {
        return user;
    }

    public String getToken() {
        return token;
    }
}
