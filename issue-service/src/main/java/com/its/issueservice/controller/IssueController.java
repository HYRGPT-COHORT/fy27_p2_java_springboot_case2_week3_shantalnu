package com.its.issueservice.controller;

import com.its.issueservice.entity.Issue;
import com.its.issueservice.service.IssueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/issues")
@Tag(name = "Issue Management", description = "APIs for managing issues")
public class IssueController {

    @Autowired
    private IssueService issueService;

    @PostMapping
    @Operation(summary = "Create a new issue")
    public ResponseEntity<Map<String, Object>> createIssue(@RequestBody Issue issue) {
        Issue created = issueService.createIssue(issue);
        Map<String, Object> response = Map.of(
                "message", "Issue created successfully",
                "issueId", created.getId()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @Operation(summary = "Retrieve all issues")
    public ResponseEntity<List<Issue>> getAllIssues() {
        return ResponseEntity.ok(issueService.getAllIssues());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Retrieve a specific issue by ID")
    public ResponseEntity<Issue> getIssueById(@PathVariable Integer id) {
        return ResponseEntity.ok(issueService.getIssueById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a specific issue by ID")
    public ResponseEntity<Issue> updateIssue(@PathVariable Integer id, @RequestBody Issue issue) {
        return ResponseEntity.ok(issueService.updateIssue(id, issue));
    }

    @GetMapping("/project/{projectId}")
    @Operation(summary = "Retrieve issues for a specific project (Inter-service communication)")
    public ResponseEntity<List<Issue>> getIssuesByProjectId(@PathVariable Integer projectId) {
        return ResponseEntity.ok(issueService.getIssuesByProjectId(projectId));
    }

    @GetMapping("/owner/{ownerId}")
    @Operation(summary = "Retrieve issues owned by a specific user (Inter-service communication)")
    public ResponseEntity<List<Issue>> getIssuesByOwnerId(@PathVariable Integer ownerId) {
        return ResponseEntity.ok(issueService.getIssuesByOwnerId(ownerId));
    }

    @GetMapping("/assignee/{assigneeId}")
    @Operation(summary = "Retrieve issues assigned to a specific user (Inter-service communication)")
    public ResponseEntity<List<Issue>> getIssuesByAssigneeId(@PathVariable Integer assigneeId) {
        return ResponseEntity.ok(issueService.getIssuesByAssigneeId(assigneeId));
    }
}
