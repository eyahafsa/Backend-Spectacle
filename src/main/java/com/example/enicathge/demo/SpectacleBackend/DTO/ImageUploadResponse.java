package com.example.enicathge.demo.SpectacleBackend.DTO;


public class ImageUploadResponse {

    private String imageUrl; // URL of the uploaded image

    // Constructor
    public ImageUploadResponse(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    // Getter
    public String getImageUrl() {
        return imageUrl;
    }

    // Setter
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}

