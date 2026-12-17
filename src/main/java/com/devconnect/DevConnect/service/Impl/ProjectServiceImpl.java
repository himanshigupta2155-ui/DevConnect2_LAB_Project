package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.CreateProjectRequest;
import com.devconnect.DevConnect.dto.project.ProjectResponse;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.MemberRole;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.ProjectMember;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;


@Service
public class ProjectServiceImpl implements ProjectService {

//    private final Map<Long, Project> projectStore = new ConcurrentHashMap<>();
//    private final AtomicLong counter = new AtomicLong(1);
    private final DeveloperRepository developerRepository;
    private final ProjectRepository projectRepository;
    private final SkillRepository skillRepository;

    public ProjectServiceImpl (ProjectRepository projectRepository,
                               DeveloperRepository developerRepository,
                               SkillRepository skillRepository){
        this.developerRepository=developerRepository;
        this.projectRepository=projectRepository;
        this.skillRepository=skillRepository;
    }
    @Override
    public List<ProjectResponse> getAllProjects(){
//        return new ArrayList<>(projectStore.values());
        return projectRepository.findAll().stream().map(ProjectResponse::from).toList();
    }

//    @Override
//    public List<Project> getAllProjects() {
//        return List.of();
//    }
    @Override
    public List<ProjectResponse> getAllProjectsBySkill(String skill){
//        if(skill==null)return new ArrayList<>();
//        List<Project> requiredSkills = new ArrayList<>();
//        for(Project project:projectStore.values()){
//            if(project.getSkills()==null)continue;
//            if(project.getSkills().contains(skill)){
//                requiredSkills.add(project);
//            }
//        }
//        return requiredSkills;
        if(skill==null || skill.isBlank()){
            return new ArrayList<>();
        }
        return projectRepository.findDistinctByTechStack_NameIgnoreCase(skill).stream().map(ProjectResponse::from).toList();
    }

    @Override
    public ProjectResponse getProjectById(Long id) {
//        if(!projectStore.containsKey(id)){
//            return null;
//        }
//        return projectStore.get(id);
       Project project = projectRepository.findById(id)
                .orElseThrow(()->new RuntimeException("This id does not exist"+id));
       return ProjectResponse.from(project);
    }

    @Override
    public List<ProjectResponse> getAllProjectsForDeveloper(Long id) {
        return projectRepository.findByOwner_DeveloperId(id).stream().map(ProjectResponse::from).toList();
    }

    @Override
    public ProjectResponse createProject(CreateProjectRequest request) {
//        boolean emailTaken = projectStore.values().stream()
//                .anyMatch(d->d.getEmail()!=null && d.getEmail().equalsIgnoreCase(project.getEmail()));
//        if(emailTaken){
//            throw new RuntimeException("Email already Registered :" +project.getEmail());
//        }
//        if(project.getSkills()==null){
//           project.setSkills(new ArrayList<>());
//        }
//        project.setId(counter.getAndIncrement());
//        project.setCreatedAt(LocalDateTime.now());
//        projectStore.put(project.getId(),project);
//        return project;
        Developer owner = developerRepository.findById(request.getOwnerDeveloperId())
                .orElseThrow(()->new RuntimeException("Developer not found with this id"+request.getOwnerDeveloperId()));
        Project project = new Project();

        project.setProjectTitle(request.getTitle());
        project.setDescription(request.getDescription());
        project.setOwner(owner);
        project.setMaxTeamSize(request.getMaxTeamSize());
        project.setDeadline(request.getDeadline());
        project.setGitHubUrl(request.getRepositoryUrl());
        project.setStatus("OPEN");


        ProjectMember ownerMembership= new ProjectMember();
        ownerMembership.setProject(project);
        ownerMembership.setDeveloper(owner);
        ownerMembership.setStatus("ACTIVE");
        ownerMembership.setRole(MemberRole.OWNER);
        project.getMembers().add(ownerMembership);
        Project saved = projectRepository.save(project);
        return ProjectResponse.from(saved);


    }


    @Override
    public ProjectResponse updateProject(Long id, Map<String, Object> updatedProject) {
//        if(!projectStore.containsKey(id)){
//            throw new RuntimeException("Project not found with this"+ id);
//        }
////        updatedProject.setId(id);
////        updatedProject.createdAt(LocalDateTime.now());
//        Project existingProject = projectStore.get(id);
//        String newName = (String)updatedProject.get("projectTitle");
//
////        updatedProject.setProjectTitle(newName);
//        existingProject.setProjectTitle(newName);
////        existingProject.setCreatededAt(LocalDateTime.now());
//        projectStore.put(id,existingProject);
//        return existingProject;
        Project existingProject = projectRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Project not found with this id"+id));

        String newName = (String) updatedProject.get("projectTitle");
        if(newName!=null){
            existingProject.setProjectTitle(newName);
        }
        Project savedProject =  projectRepository.save(existingProject);
        return ProjectResponse.from(savedProject);

    }

    @Override
    public ProjectResponse updateEntireProject(Long id, CreateProjectRequest updatedProject) {
//        if(!projectStore.containsKey(id)){
//            throw new RuntimeException("Project not found with this"+ id);
//        }
//        updatedProject.setId(id);
//        projectStore.put(id,updatedProject);
//        return updatedProject;
        Project existingProject = projectRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Project not found with this id"+id));

        existingProject.setProjectTitle(updatedProject.getTitle());
        existingProject.setDescription(updatedProject.getDescription());
//        existingProject.setOwner(updatedProject.getOwner());
        existingProject.setDeadline(updatedProject.getDeadline());
        existingProject.setMaxTeamSize(updatedProject.getMaxTeamSize());
//        existingProject.setStatus(updatedProject.getStatus());
        existingProject.setGitHubUrl(updatedProject.getRepositoryUrl());

        Project savedProject = projectRepository.save(existingProject);
        return ProjectResponse.from(savedProject);

    }
}
