package com.prathamesh.projectmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.prathamesh.projectmanagement.dto.ProjectDTO;
import com.prathamesh.projectmanagement.entity.Project;
import com.prathamesh.projectmanagement.service.ProjectService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:5174")
@RestController
@RequestMapping("/api/projects")
@Validated
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @PostMapping
    public ResponseEntity<Project> saveProject(@Valid @RequestBody ProjectDTO projectDTO) {

        Project savedProject = projectService.saveProject(projectDTO);

        return new ResponseEntity<>(savedProject, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {

        List<Project> projects = projectService.getAllProjects();

        return ResponseEntity.ok(projects);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable Integer id) {

        Project project = projectService.getProjectById(id);

        return ResponseEntity.ok(project);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Project> updateProject(
            @PathVariable Integer id,
            @Valid @RequestBody ProjectDTO projectDTO) {

        Project updatedProject = projectService.updateProject(id, projectDTO);

        return ResponseEntity.ok(updatedProject);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProject(@PathVariable Integer id) {

        projectService.deleteProject(id);

        return ResponseEntity.ok("Project deleted successfully");
    }
}