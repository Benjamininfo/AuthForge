package com.auth.authForge.project.services;

import com.auth.authForge.auth.models.User;
import com.auth.authForge.auth.repositories.UserRepository;
import com.auth.authForge.project.dtos.ProjectDto;
import com.auth.authForge.project.dtos.ProjectListDto;
import com.auth.authForge.project.mappers.ProjectMapper;
import com.auth.authForge.project.models.Project;
import com.auth.authForge.project.repositories.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProjectMapper mapper;

    @Override
    public Optional<Project> detailProject(Long id) {
        return projectRepository.findById(id);
    }

    @Override
    public Optional<Project> detailMyProject(Long id, String username) {
        return projectRepository.findByIdAndUserUsername(id, username);
    }

    @Override
    public Page<ProjectListDto> listAll(Pageable pageable) {
        return projectRepository
                .findAll(pageable)
                .map(mapper::toListDTO);
    }

    @Override
    public Page<ProjectListDto> myListAll(Pageable pageable, String username) {
        Optional<User> user = userRepository.findByUsername(username);
        Page<Project> projects = projectRepository.findByUserId(pageable, user.orElseThrow().getId());
        return projects.map(mapper::toListDTO);
    }

    @Override
    public Project createProject(Project project, String username) {
        project.setDate(new Date());
        Optional<User> user = userRepository.findByUsername(username);
        project.setUser(user.orElseThrow());
        return projectRepository.save(project);
    }

    @Override
    public Project updateProject(Project project) {
        return projectRepository.save(project);
    }

    @Override
    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }

    @Override
    public ProjectDto toDto(Project project) {
        return mapper.toDto(project);
    }
}
