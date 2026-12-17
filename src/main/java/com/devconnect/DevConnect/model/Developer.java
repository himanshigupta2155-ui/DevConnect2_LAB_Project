package com.devconnect.DevConnect.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="developers")
public class Developer {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="developer_id",insertable=false)
    private Long developerId;
//    @EmbeddedId
//    private DeveloperPrimaryKey developerPrimaryKey;

    @Column(name="developer_name",nullable=false)
    private String name;

    @Column(name="developer_email",nullable=false,unique = true)
    private String email;

    @Column(name="developer_phoneNumber",nullable=false,unique=true)
    private String phoneNumber;

    @Column(name="developer_gitHubUrl")
    private String gitHubUrl;

    @Column(name="developer_linkedInUrl")
    private String linkedInUrl;

    @Column(name="createdAt",updatable=false)
    private LocalDateTime createdAt;

    @Column(name="updatedAt",updatable=false)
    private LocalDateTime updatedAt;

    @Column(name="developer_bio",nullable=false,unique=true)
    private String bio;

//    @ElementCollection(fetch = FetchType.LAZY)
//    @CollectionTable(
//            name="developer_skills",
//            joinColumns = @JoinColumn(name="developer_id"),
//            foreignKey = @ForeignKey(name="developer_skills_developer_fk")
//    )

//    ------MANY-TO-MANY WITH SKILLS---------
    @ManyToMany(fetch=FetchType.LAZY)
    @JoinTable(
            name="developers_skills",
            joinColumns = @JoinColumn(name="developer_id"),
            inverseJoinColumns = @JoinColumn(name="skill_id")

    )
    private List<Skill> skills = new ArrayList<>();

//    -------ONE-TO-MANY WITH PROJECTS---------

    @OneToMany(mappedBy="owner",cascade = CascadeType.ALL)
    @JsonIgnore
    List<Project> ownedProjects = new ArrayList<>();


    @Column(name="yearsOfExperience")
    private Double yearsOfExperience;

    @PrePersist
    protected void onCreate(){
        createdAt=LocalDateTime.now();
    }

    public Developer(){

    }
    public Developer(String name, String email, String phoneNumber) {
//        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.createdAt = LocalDateTime.now();
        this.skills = new ArrayList<>();
    }
    public Long getId(){
        return developerId;
    }
    public void setId(Long id){
        this.developerId=id;
    }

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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public List<Skill> getSkills() {
        return skills;
    }

    //    public void setSkills(List<String>skills){
//        this.skills=skills;
//    }
    public void addSkills(List<Skill> skills) {
    if(this.skills==null)
    {
        this.skills=new ArrayList<>();
    }
    this.skills.addAll(skills);
}
public void addSkill(Skill skill){
        if(this.skills==null){
            this.skills=new ArrayList<>();
        }
        this.skills.add(skill);
}

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Double yearsOfExperience) {

        this.yearsOfExperience = yearsOfExperience;
    }

    public String getGitHubUrl() {
        return gitHubUrl;
    }
    public void setGitHubUrl(String gitHubUrl){
        this.gitHubUrl = gitHubUrl;
    }

    public String getLinkedInUrl() {
        return linkedInUrl;
    }
    public void setLinkedInUrl(String linkedInUrl){
        this.linkedInUrl = linkedInUrl;
    }



    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt=createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    public List<Project> getOwnedProjects(){
        return ownedProjects;
    }
}
