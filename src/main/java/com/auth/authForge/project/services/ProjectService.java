package com.auth.authForge.project.services;

import com.auth.authForge.project.dtos.ProjectDto;
import com.auth.authForge.project.dtos.ProjectListDto;
import com.auth.authForge.project.models.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ProjectService {

    Optional<Project> detailProject(Long id);

    Optional<Project> detailMyProject(Long id, String username);

    Page<ProjectListDto> listAll(Pageable pageable);

    Page<ProjectListDto> myListAll(Pageable pageable, String name);

    Project createProject(Project project, String username);

    Project updateProject(Project project);

    void deleteProject(Long id);

    ProjectDto toDto(Project project);
}
