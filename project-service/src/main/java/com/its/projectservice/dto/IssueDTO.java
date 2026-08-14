package com.its.projectservice.dto;

import java.time.LocalDate;

public class IssueDTO {
    private Integer id;
    private String summary;
    private String description;
    private String status;
    private String priority;
    private String type;
    private Integer project;
    private Integer assignee;
    private Integer createdBy;
    private LocalDate createdOn;
    private LocalDate lastUpdated;
    private String sprint;
    private Integer storyPoint;
    private String tags;

    public IssueDTO() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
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
