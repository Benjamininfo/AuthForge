package com.auth.authForge.project.repositories;

import com.auth.authForge.project.models.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    Page<Project> findByUserId(Pageable pageable, Long userId);
    Optional<Project> findByIdAndUserUsername(Long id, String username);
}
