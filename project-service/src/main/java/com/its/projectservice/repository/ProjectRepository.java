package com.its.projectservice.repository;

import com.its.projectservice.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Integer> {
    List<Project> findByProjectOwner(Integer projectOwner);
    Optional<Project> findByProjectName(String projectName);
}
