package com.its.issueservice.service;

import com.its.issueservice.entity.Issue;
import com.its.issueservice.exception.ResourceNotFoundException;
import com.its.issueservice.repository.IssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class IssueServiceImpl implements IssueService {

    @Autowired
    private IssueRepository issueRepository;

    @Override
    public Issue createIssue(Issue issue) {
        issue.setCreatedOn(LocalDate.now());
        issue.setLastUpdated(LocalDate.now());
        if (issue.getStatus() == null) {
            issue.setStatus(Issue.Status.OPEN);
        }
        return issueRepository.save(issue);
    }

    @Override
    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }

    @Override
    public Issue getIssueById(Integer id) {
        return issueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Issue not found with id: " + id));
    }

    @Override
    public Issue updateIssue(Integer id, Issue updatedIssue) {
        Issue existing = getIssueById(id);
        if (updatedIssue.getSummary() != null) existing.setSummary(updatedIssue.getSummary());
        if (updatedIssue.getDescription() != null) existing.setDescription(updatedIssue.getDescription());
        if (updatedIssue.getPriority() != null) existing.setPriority(updatedIssue.getPriority());
        if (updatedIssue.getStatus() != null) existing.setStatus(updatedIssue.getStatus());
        if (updatedIssue.getType() != null) existing.setType(updatedIssue.getType());
        if (updatedIssue.getAssignee() != null) existing.setAssignee(updatedIssue.getAssignee());
        if (updatedIssue.getSprint() != null) existing.setSprint(updatedIssue.getSprint());
        if (updatedIssue.getStoryPoint() != null) existing.setStoryPoint(updatedIssue.getStoryPoint());
        if (updatedIssue.getTags() != null) existing.setTags(updatedIssue.getTags());
        existing.setLastUpdated(LocalDate.now());
        return issueRepository.save(existing);
    }

    @Override
    public List<Issue> getIssuesByProjectId(Integer projectId) {
        return issueRepository.findByProject(projectId);
    }

    @Override
    public List<Issue> getIssuesByOwnerId(Integer ownerId) {
        return issueRepository.findByCreatedBy(ownerId);
    }

    @Override
    public List<Issue> getIssuesByAssigneeId(Integer assigneeId) {
        return issueRepository.findByAssignee(assigneeId);
    }
}
