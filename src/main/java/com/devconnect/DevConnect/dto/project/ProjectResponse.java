package com.devconnect.DevConnect.dto.project;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.ProjectMember;

import java.lang.reflect.Member;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class ProjectResponse {
    private Long id;
    private String title;
    private String description;
    private Long ownerDeveloperId;
    private Integer maxTeamSize;
    private String ownerName;
    private int currentMemberCount;
    private LocalDateTime deadline;
    private String repositoryUrl;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<MemberSummary>members;

    public static class MemberSummary{
        private Long developerId;
        private String developerName;
        private String role;
        private String status;

        public MemberSummary(){};
        public static MemberSummary from(ProjectMember pm){
            MemberSummary summary = new MemberSummary();
            summary.developerId=pm.getDeveloper().getId();
            summary.developerName=pm.getDeveloper().getName();
            summary.role=pm.getRole().name();
            summary.status=pm.getStatus();
            return summary;
        }
        public Long getDeveloperId(){return developerId;}
        public String getDeveloperName(){return developerName;}
        public String getRole(){return role;}
        public String getStatus(){return status;}
    }

    public static ProjectResponse from(Project project){
        ProjectResponse response = new ProjectResponse();
        response.id = project.getProjectId();
        response.title = project.getProjectTitle();
        response.description = project.getDescription();
        response.ownerDeveloperId = project.getOwner().getId();
        response.ownerName = project.getOwner().getName();
        response.repositoryUrl = project.getGitHubUrl();
        response.deadline = project.getDeadline();
        response.maxTeamSize = project.getMaxTeamSize();
        response.status = project.getStatus();

        if(project.getMembers()!=null){
            response.members = project.getMembers()
                    .stream()
                    .map(MemberSummary::from)
                    .collect(Collectors.toList());

            response.currentMemberCount = (int)project.getMembers()
                    .stream()
                    .filter(pm->"ACTIVE".equals(pm.getStatus())).count();

        }
        else{
            response.members=List.of();
            response.currentMemberCount=0;

        }
        response.createdAt=project.getCreatedAt();
//        response.updatedAt=project.getUpdatedAt();
        return response;


    }
    public ProjectResponse(){};

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Integer getMaxTeamSize() {
        return maxTeamSize;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public int getCurrentMemberCount() {
        return currentMemberCount;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public String getRepositoryUrl() {
        return repositoryUrl;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public List<MemberSummary> getMembers() {
        return members;
    }

}
