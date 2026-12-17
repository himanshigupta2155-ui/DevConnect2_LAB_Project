package com.devconnect.DevConnect.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="skills")
public class Skill {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false,length=100)
     private String name;

    @Column(nullable=false,length=100)
    private String category;

    @ManyToMany(mappedBy="skills")
    @JsonIgnore
    private List<Developer> developers = new ArrayList<>();

    @ManyToMany(mappedBy = "techStack")
    @JsonIgnore
    private List<Project> projects = new ArrayList<>();

    public Skill(){};

    public Skill(String name,String category){
        this.name=name;
        this.category=category;
    }
    public Long getId(){

        return id;
    }
    public Long setId(Long id){

        return this.id=id;
    }
    public String getName(){

        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getCategory(String category){

        return category;
    }
    public String setCategory(String category){

        return this.category=category;
    }

    public List<Developer> getDevelopers(){
        return developers;
    }
    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}
