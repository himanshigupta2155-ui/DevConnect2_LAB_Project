package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.project.CreateProjectRequest;
import com.devconnect.DevConnect.dto.project.ProjectResponse;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.service.Impl.ProjectServiceImpl;
import com.devconnect.DevConnect.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;
    public ProjectController(ProjectService projectService){
        this.projectService = projectService;
    }
    @GetMapping
    public ResponseEntity<List<ProjectResponse>> getAllProjects(){
//        List<Project> projects = projectService.getAllProjects();
//        if(projects==null || projects.isEmpty()){
//            return ResponseEntity.notFound().build();
//        }
        return ResponseEntity.ok(projectService.getAllProjects());
    }
    @GetMapping("/search")
    public ResponseEntity<List<ProjectResponse>> getAllProjectsBySkill(@RequestParam String skill){
        return ResponseEntity.ok(projectService.getAllProjectsBySkill(skill));
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProjectById(@PathVariable Long id){
//        Project project= projectService.getProjectById(projectId);
//        if(project==null){
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//        }
        return ResponseEntity.ok(projectService.getProjectById(id));

    }

    @GetMapping("/developers/{id}")
    public ResponseEntity<List<ProjectResponse>> getAllProjectsForDeveloper(@PathVariable Long id){
        return ResponseEntity.ok(projectService.getAllProjectsForDeveloper(id));
    }

    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(@Valid @RequestBody CreateProjectRequest request){
//        Project newProject = projectService.createProject(project);
//        if(project==null){
//            return ResponseEntity.status(HttpStatus.CONFLICT).build();
//        }
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProjectResponse> updateProject(@PathVariable Long id, @RequestBody Map<String,Object> updatedValues){
        ProjectResponse newProject = projectService.updateProject(id,updatedValues);
        if(newProject==null){
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.ok(newProject);

    }
    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponse> updateEntireProject(@PathVariable Long id, @RequestBody CreateProjectRequest project){
        ProjectResponse newProject =  projectService.updateEntireProject(id,project);
        if(newProject==null){
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
//        return ResponseEntity.status(HttpStatus.CREATED).body(newProject);
        return ResponseEntity.ok(newProject);
    }
}
