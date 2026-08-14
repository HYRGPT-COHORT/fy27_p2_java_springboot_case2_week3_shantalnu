package com.its.issueservice.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "issue")
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String summary;

    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @Enumerated(EnumType.STRING)
    private Type type;

    @Column(name = "project", nullable = false)
    private Integer project;

    @Column(name = "assignee")
    private Integer assignee;

    @Column(name = "created_by", nullable = false)
    private Integer createdBy;

    @Column(name = "created_on")
    private LocalDate createdOn;

    @Column(name = "last_updated")
    private LocalDate lastUpdated;

    private String sprint;

    @Column(name = "story_point")
    private Integer storyPoint;

    private String tags;

    public enum Priority { LOW, MEDIUM, HIGH, CRITICAL }
    public enum Status { OPEN, IN_PROGRESS, IN_REVIEW, RESOLVED, CLOSED }
    public enum Type { BUG, FEATURE, TASK, IMPROVEMENT, STORY }

    public Issue() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public Type getType() { return type; }
    public void setType(Type type) { this.type = type; }
    public Integer getProject() { return project; }
    public void setProject(Integer project) { this.project = project; }
    public Integer getAssignee() { return assignee; }
    public void setAssignee(Integer assignee) { this.assignee = assignee; }
    public Integer getCreatedBy() { return createdBy; }
    public void setCreatedBy(Integer createdBy) { this.createdBy = createdBy; }
    public LocalDate getCreatedOn() { return createdOn; }
    public void setCreatedOn(LocalDate createdOn) { this.createdOn = createdOn; }
    public LocalDate getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDate lastUpdated) { this.lastUpdated = lastUpdated; }
    public String getSprint() { return sprint; }
    public void setSprint(String sprint) { this.sprint = sprint; }
    public Integer getStoryPoint() { return storyPoint; }
    public void setStoryPoint(Integer storyPoint) { this.storyPoint = storyPoint; }
    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }
}
