package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.ProjectMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectMemberRepository extends JpaRepository<ProjectMember,Long> {
    List<ProjectMember> findByProject(Project project);
    boolean existsByProjectAndDeveloper(Project project, Developer developer);
    long countByProject(Project project);


}
