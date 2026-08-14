package com.its.projectservice.service;

import com.its.projectservice.client.IssueServiceClient;
import com.its.projectservice.dto.IssueDTO;
import com.its.projectservice.entity.Project;
import com.its.projectservice.exception.ResourceNotFoundException;
import com.its.projectservice.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private IssueServiceClient issueServiceClient;

    @Override
    public Project createProject(Project project) {
        return projectRepository.save(project);
    }

    @Override
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    public Project getProjectById(Integer id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + id));
    }

    @Override
    public Project updateProject(Integer id, Project updatedProject) {
        Project existing = getProjectById(id);
        if (updatedProject.getProjectName() != null) existing.setProjectName(updatedProject.getProjectName());
        if (updatedProject.getProjectOwner() != null) existing.setProjectOwner(updatedProject.getProjectOwner());
        if (updatedProject.getStartDate() != null) existing.setStartDate(updatedProject.getStartDate());
        if (updatedProject.getEndDate() != null) existing.setEndDate(updatedProject.getEndDate());
        return projectRepository.save(existing);
    }

    @Override
    public void deleteProject(Integer id) {
        getProjectById(id);
        projectRepository.deleteById(id);
    }

    @Override
    public List<Project> getProjectsByOwner(Integer ownerId) {
        return projectRepository.findByProjectOwner(ownerId);
    }

    @Override
    public List<IssueDTO> getIssuesByProjectId(Integer projectId) {
        getProjectById(projectId);
        return issueServiceClient.getIssuesByProjectId(projectId);
    }

    @Override
    public List<IssueDTO> getIssuesByProjectName(String projectName) {
        Project project = projectRepository.findByProjectName(projectName)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with name: " + projectName));
        return issueServiceClient.getIssuesByProjectId(project.getId());
    }
}
