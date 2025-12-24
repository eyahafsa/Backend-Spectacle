package com.example.enicathge.demo.SpectacleBackend;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class SpectacleNotFoundException extends RuntimeException {
    public SpectacleNotFoundException(Long id) {
        super("Spectacle not found with id " + id);
    }
}
