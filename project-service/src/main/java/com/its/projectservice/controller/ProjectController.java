package com.its.projectservice.controller;

import com.its.projectservice.dto.IssueDTO;
import com.its.projectservice.entity.Project;
import com.its.projectservice.service.ProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/projects")
@Tag(name = "Project Management", description = "APIs for managing projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @PostMapping
    @Operation(summary = "Create a new project")
    public ResponseEntity<Map<String, Object>> createProject(@RequestBody Project project) {
        Project created = projectService.createProject(project);
        Map<String, Object> response = Map.of(
                "message", "Project created successfully",
                "projectId", created.getId()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @Operation(summary = "Retrieve all projects")
    public ResponseEntity<List<Project>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    @GetMapping("/{projectId}")
    @Operation(summary = "Retrieve a specific project by ID")
    public ResponseEntity<Project> getProjectById(@PathVariable Integer projectId) {
        return ResponseEntity.ok(projectService.getProjectById(projectId));
    }

    @PutMapping("/{projectId}")
    @Operation(summary = "Update a specific project by ID")
    public ResponseEntity<Project> updateProject(@PathVariable Integer projectId, @RequestBody Project project) {
        return ResponseEntity.ok(projectService.updateProject(projectId, project));
    }

    @DeleteMapping("/{projectId}")
    @Operation(summary = "Delete a specific project by ID")
    public ResponseEntity<Map<String, Object>> deleteProject(@PathVariable Integer projectId) {
        projectService.deleteProject(projectId);
        return ResponseEntity.ok(Map.of("message", "Project deleted successfully"));
    }

    @GetMapping("/owner/{ownerId}")
    @Operation(summary = "Retrieve projects owned by a specific user")
    public ResponseEntity<List<Project>> getProjectsByOwner(@PathVariable Integer ownerId) {
        return ResponseEntity.ok(projectService.getProjectsByOwner(ownerId));
    }

    @GetMapping("/{projectId}/issues")
    @Operation(summary = "Retrieve issues for a project by project ID (Inter-service communication)")
    public ResponseEntity<List<IssueDTO>> getIssuesByProjectId(@PathVariable Integer projectId) {
        return ResponseEntity.ok(projectService.getIssuesByProjectId(projectId));
    }

    @GetMapping("/projectName/{projectName}/issues")
    @Operation(summary = "Retrieve issues for a project by project name (Inter-service communication)")
    public ResponseEntity<List<IssueDTO>> getIssuesByProjectName(@PathVariable String projectName) {
        return ResponseEntity.ok(projectService.getIssuesByProjectName(projectName));
    }
}
