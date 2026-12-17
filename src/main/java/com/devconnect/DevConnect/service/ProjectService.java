package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.project.CreateProjectRequest;
import com.devconnect.DevConnect.dto.project.ProjectResponse;
import com.devconnect.DevConnect.model.Project;

import java.util.List;
import java.util.Map;

public interface ProjectService {
    public List<ProjectResponse> getAllProjects();

    public List<ProjectResponse> getAllProjectsBySkill(String skill);

    public ProjectResponse getProjectById(Long id);

    public List<ProjectResponse> getAllProjectsForDeveloper(Long id);

    public ProjectResponse createProject(CreateProjectRequest request);

    public ProjectResponse updateProject(Long id, Map<String,Object> updatedProject);



    public ProjectResponse updateEntireProject(Long id,CreateProjectRequest updatedProject);

}
