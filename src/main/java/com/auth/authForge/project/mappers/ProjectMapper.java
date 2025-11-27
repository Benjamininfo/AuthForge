package com.auth.authForge.project.mappers;

import com.auth.authForge.project.dtos.ProjectDto;
import com.auth.authForge.project.dtos.ProjectListDto;
import com.auth.authForge.project.models.Project;
import org.springframework.stereotype.Component;

@Component
public class ProjectMapper {
    public ProjectListDto toListDTO(Project project) {
        return ProjectListDto.builder()
                .id(project.getId())
                .name(project.getName())
                .description(project.getDescription())
                .finish(project.isFinish())
                .date(project.getDate() != null ? project.getDate().toString() : null)
                .username(project.getUser() != null ? project.getUser().getUsername() : null)
                .build();
    }
    public ProjectDto toDto(Project project) {
        return ProjectDto.builder()
                .name(project.getName())
                .description(project.getDescription())
                .finish(project.isFinish())
                .date(project.getDate() != null ? project.getDate().toString() : null)
                .username(project.getUser() != null ? project.getUser().getUsername() : null)
                .todos(project.getTodos())
                .build();

    }
}
