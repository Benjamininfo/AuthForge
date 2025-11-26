package com.auth.authForge.auth.repositories;

import com.auth.authForge.auth.models.Role;
import com.auth.authForge.auth.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}
