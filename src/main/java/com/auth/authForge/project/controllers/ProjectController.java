package com.auth.authForge.project.controllers;

import com.auth.authForge.project.dtos.ProjectDto;
import com.auth.authForge.project.dtos.ProjectListDto;
import com.auth.authForge.project.models.Project;
import com.auth.authForge.project.services.ProjectService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@SecurityRequirement(name = "bearerAuth")
@RequestMapping("/api/project")
@CrossOrigin(origins = "http://localhost:3000", originPatterns = "*")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @GetMapping
    private Page<ProjectListDto> listAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ){
        final Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return projectService.listAll(pageable);
    }

    @GetMapping("/my")
    private Page<ProjectListDto> listAllByUser(
            Authentication authentication,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ){
        final Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        String username = authentication.getName();
        return projectService.myListAll(pageable, username);
    }

    @GetMapping("/my/{id}")
    private ResponseEntity<?> detailMyProject(
            @PathVariable Long id,
            Authentication authentication
    ){
        String username = authentication.getName();
        Optional<Project> oProject = projectService.detailMyProject(id, username);
        if (oProject.isPresent()){
            return ResponseEntity.ok(projectService.toDto(oProject.orElseThrow()));
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}")
    private ResponseEntity<?> detailProject(@PathVariable Long id){
        Optional<Project> oProject = projectService.detailProject(id);
        if (oProject.isPresent()){
            return ResponseEntity.ok(projectService.toDto(oProject.orElseThrow()));
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/create")
    private ResponseEntity<?> createProject(
            Authentication authentication,
            @Valid @RequestBody Project project
    ){
        String username = authentication.getName();
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(projectService.createProject(project, username));
    }

    @PutMapping("/{id}")
    private ResponseEntity<?> updateProject(
            @Valid @RequestBody Project project,
            @PathVariable Long id
    ){
        Optional<Project> oProject = projectService.detailProject(id);
        if (oProject.isPresent()){
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(projectService.updateProject(project));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<?> deleteProject(
            @PathVariable Long id
    ){
        Optional<Project> oProject = projectService.detailProject(id);
        if (oProject.isPresent()){
            projectService.deleteProject(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
