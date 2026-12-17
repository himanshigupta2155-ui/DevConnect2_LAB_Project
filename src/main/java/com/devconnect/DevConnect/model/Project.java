package com.devconnect.DevConnect.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import javax.annotation.processing.Generated;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;



@Entity
@Table(
        name="projects"
)
public class Project {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long projectId;

    @Column(name="project_title",nullable=false)
    private String projectTitle;

    @Column(name="project_description",nullable=false)
    private String description;

    @ManyToMany(fetch=FetchType.LAZY)
    @JoinTable(
              name="project_tech_stack",
              joinColumns = @JoinColumn(name="project_id"),
              inverseJoinColumns = @JoinColumn(name="skill_id")
    )
    private List<Skill> techStack;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="owner_id",nullable=false)
    private Developer owner;

//    @Column(name="project_owner",nullable=false)
//    private Long ownerId;

    @Column(name="githubUrl",nullable=false)
    private String gitHubUrl;


    @Column(name="deadline")
    private LocalDateTime deadline;

    @Column(name="max_team_size")
    private Integer maxTeamSize;

    @Column(name="status")
    private String status;

    @OneToMany(mappedBy = "project",cascade=CascadeType.ALL)
    @JsonIgnore
    private List<ProjectMember>members=new ArrayList<>();

    @Column(name="created_at",updatable=false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate(){
        this.createdAt=LocalDateTime.now();
    }

    public Project(){};

    public Long getProjectId() {

        return projectId;
    }

    public void setProjectId(Long projectId) {

        this.projectId = projectId;
    }

    public String getProjectTitle() {

        return projectTitle;
    }

    public void setProjectTitle(String projectTitle) {

        this.projectTitle = projectTitle;
    }

    public String getDescription() {

        return description;
    }

    public void setDescription(String description) {

        this.description = description;
    }

    public List<Skill> getTechStack() {

        return techStack;
    }

    public void setTechStack(List<Skill> techStack) {
            this.techStack=techStack;
    }

    public Developer getOwner() {
        return owner;
    }

    public void setOwner(Developer owner) {
        this.owner = owner;
    }

    public String getGitHubUrl() {
        return gitHubUrl;
    }

    public void setGitHubUrl(String gitHubUrl) {
        this.gitHubUrl = gitHubUrl;
    }

    public List<ProjectMember> getMembers() {
        return members;
    }

    public void addMembers(List<ProjectMember> members) {

        if(members==null || members.isEmpty()){
            return;
        }
        this.members.addAll(members);
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getMaxTeamSize() {
        return maxTeamSize;
    }

    public void setMaxTeamSize(Integer maxTeamSize) {
        this.maxTeamSize = maxTeamSize;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }
    public void setDeadline(LocalDateTime deadline) {
        this.deadline=deadline;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
