package com.devconnect.DevConnect.dto.project;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public class CreateProjectRequest {

    @NotBlank(message="Project Title is required and must not be blank")
    @Size(min=3,max=200,message="Project title must be between 3 and 200 characters")
    private String title;

    @NotBlank(message="Project description is required and must not be blank")
    @Size(min=3,max=500,message="Project description is required and must not be blank")
    private String description;

    @NotNull(message="OwnerDeveloperId is required")
    @Positive(message="OwnerDeveloperId must be a positive integer")
    private Long ownerDeveloperId;

    @Future(message="Project deadline must be a future date")
    private LocalDateTime deadline;

    @Positive(message="Max teamSize must be a positive integer")
    private Integer teamSize;

    @Size(max=500,message="RepositoryUrl must not exceed 500 characters")

    private String repositoryUrl;

    public CreateProjectRequest(){};

    public CreateProjectRequest(
            String title,
            String description,
            Long ownerDeveloperId,
            Integer teamSize,
            String repositoryUrl,
            LocalDateTime deadline
    ){
        this.title=title;
        this.description=description;
        this.deadline=deadline;
        this.repositoryUrl=repositoryUrl;
        this.teamSize=teamSize;
        this.ownerDeveloperId=ownerDeveloperId;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getOwnerDeveloperId() {
        return ownerDeveloperId;
    }

    public void setOwnerDeveloperId(Long ownerDeveloperId) {
        this.ownerDeveloperId = ownerDeveloperId;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDateTime deadline) {
        this.deadline = deadline;
    }

    public Integer getTeamSize() {
        return teamSize;
    }

    public void setTeamSize(Integer teamSize) {
        this.teamSize = teamSize;
    }

    public String getRepositoryUrl() {
        return repositoryUrl;
    }

    public void setRepositoryUrl(String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
    }

    public Integer getMaxTeamSize() {
        return teamSize;
    }
}
