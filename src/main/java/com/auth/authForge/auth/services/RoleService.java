package com.auth.authForge.auth.services;

import com.auth.authForge.auth.models.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface RoleService {

    Optional<Role> detailRole(Long id);

    Page<Role> listAll(Pageable pageable);

    Role createRole(Role role);

    Role updateRole(Role role);

    void deleteRole(Long id);
}
