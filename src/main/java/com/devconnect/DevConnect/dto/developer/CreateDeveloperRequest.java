package com.devconnect.DevConnect.dto.developer;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.URL;

public class CreateDeveloperRequest {

    @NotBlank(message="Name is required and must not be blank")
    @Size(min=2,max=100,message="Name must be between 2 and 100 characters")
    private String name;


    @NotBlank(message="Email  is required and must not be balnk")
    @Email(message="Email must be a valid email address")
    @Size(max=255,message="Email must not exceed 255 characters")
    private String email;

    @NotBlank(message="Bio is required and must not be blank")
    @Size(max=2000,message="Bio must not exceed 2000 characters")
    private String bio;


    @URL(message="Please enter a valid url")
    private String gitHubUrl;


    @NotBlank(message="Phone Number is required and must not be blank")
    @Size(min=8,max=16,message="Phone Number must be between 8 and 16 length")
    @Pattern(
            regexp = "^\\+[1-9]\\d{6,14}$",
            message="Phone Number must follow the pattern"

    )
    private String phoneNumber;


    @URL(message="Please enter a valid url")
    private String linkedInUrl;


    @NotNull(message="Years of experience is required")
    @Min(value=0,message="Years of experience cannot be negative")
    @Max(value=60,message="Years of experience cannot exceed 60")
    private Double yearsOfExperience;

    public CreateDeveloperRequest(){}


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getGitHubUrl() {
        return gitHubUrl;
    }

    public void setGitHubUrl(String gitHubUrl) {
        this.gitHubUrl = gitHubUrl;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getLinkedInUrl() {
        return linkedInUrl;
    }

    public void setLinkedInUrl(String linkedInUrl) {
        this.linkedInUrl = linkedInUrl;
    }

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }
}
