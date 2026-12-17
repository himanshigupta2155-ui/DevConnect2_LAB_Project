package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.ProjectRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project,Long> {
    List<Project> findByOwner(Developer owner);
    List<Project> findByRole(String role);
    long countByRole(ProjectRole role);
    List<Project> findByOwner_DeveloperId(Long id);
    List<Project> findDistinctByTechStack_NameIgnoreCase(String name);

    @Query("SELECT p FROM Project p LEFT JOIN FETCH p.techStack WHERE p.role=:role")
    List<Project> findByRoleWithTechStack(@Param("role") ProjectRole role);

}
