package com.its.projectservice.service;

import com.its.projectservice.dto.IssueDTO;
import com.its.projectservice.entity.Project;

import java.util.List;

public interface ProjectService {
    Project createProject(Project project);
    List<Project> getAllProjects();
    Project getProjectById(Integer id);
    Project updateProject(Integer id, Project project);
    void deleteProject(Integer id);
    List<Project> getProjectsByOwner(Integer ownerId);
    List<IssueDTO> getIssuesByProjectId(Integer projectId);
    List<IssueDTO> getIssuesByProjectName(String projectName);
}
