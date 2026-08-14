package com.its.issueservice.repository;

import com.its.issueservice.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Integer> {
    List<Issue> findByProject(Integer projectId);
    List<Issue> findByAssignee(Integer assigneeId);
    List<Issue> findByCreatedBy(Integer ownerId);
}
