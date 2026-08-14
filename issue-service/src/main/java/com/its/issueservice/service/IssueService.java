package com.its.issueservice.service;

import com.its.issueservice.entity.Issue;

import java.util.List;

public interface IssueService {
    Issue createIssue(Issue issue);
    List<Issue> getAllIssues();
    Issue getIssueById(Integer id);
    Issue updateIssue(Integer id, Issue issue);
    List<Issue> getIssuesByProjectId(Integer projectId);
    List<Issue> getIssuesByOwnerId(Integer ownerId);
    List<Issue> getIssuesByAssigneeId(Integer assigneeId);
}
