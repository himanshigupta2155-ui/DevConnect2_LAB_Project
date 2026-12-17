package com.devconnect.DevConnect.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(

name="project_members",
uniqueConstraints = @UniqueConstraint(
        columnNames = {"project_id","developer_id"},
        name="project_members_uc"
)

)
public class ProjectMember {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="developer_id",nullable=false)
    private Developer developer;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="project_id",nullable=false)
    private Project project;

    @Enumerated(EnumType.STRING)
    @Column(name="role")
    private MemberRole role;

    @Column(name="joined_at",nullable=false,updatable=false)
    private LocalDateTime joinedAt;

    @Column(name="status")
    private String status;

    @PrePersist
    protected void onCreate(){
        this.joinedAt=LocalDateTime.now();
    }

    public ProjectMember(){};

    public ProjectMember(Developer developer, Project project,MemberRole role){
            this.developer = developer;
            this.project = project;
            this.role=role;
    }


    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public Developer getDeveloper() {
        return developer;
    }

    public void setDeveloper(Developer developer) {
        this.developer = developer;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

//    public MemberRole getMemberRole() {
//        return role;
//    }

//    public void setMemberRole(MemberRole memberRole) {
//        this.role = role;
//    }

    public LocalDateTime getJoinedAt() {
        return joinedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status){
        this.status=status;
    }
    public MemberRole getRole() {
        return role;
    }
    public void setRole(MemberRole role) {
        this.role = role;
    }
}
