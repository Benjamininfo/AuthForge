package com.auth.authForge.project.models;

import com.auth.authForge.auth.models.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
@Table(name = "projects")
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @NotBlank
    private String description;

    @NotNull
    @ElementCollection
    @CollectionTable(name = "project_todos", joinColumns = @JoinColumn(name = "project_id"))
    @Column(name = "todo")
    private List<String> todos;

    private boolean finish;

    private Date date;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;
}
