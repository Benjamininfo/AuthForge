package com.auth.authForge.auth.controllers;

import com.auth.authForge.auth.models.Role;
import com.auth.authForge.auth.models.User;
import com.auth.authForge.auth.services.RoleService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@SecurityRequirement(name = "bearerAuth")
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping
    private Page<Role> listAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ){
        final Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return roleService.listAll(pageable);
    }

    @GetMapping("/{id}")
    private ResponseEntity<?> detailRole(@PathVariable Long id){
        Optional<Role> oRole = roleService.detailRole(id);
        if (oRole.isPresent()){
            return ResponseEntity.ok(oRole.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    private ResponseEntity<?> createRole(@Valid @RequestBody Role role){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(roleService.createRole(role));
    }

    @PutMapping("/{id}")
    private ResponseEntity<?> updateRole(
            @Valid @RequestBody Role role,
            @PathVariable Long id
    ){
        Optional<Role> oRole = roleService.detailRole(id);
        if (oRole.isPresent()){
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(role);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    private  ResponseEntity<?> deleteRole(@PathVariable Long id){
        Optional<Role> oRole = roleService.detailRole(id);
        if (oRole.isPresent()){
            roleService.deleteRole(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
