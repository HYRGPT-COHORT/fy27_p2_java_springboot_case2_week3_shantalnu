package com.its.projectservice.client;

import com.its.projectservice.dto.IssueDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "ISSUE-SERVICE", url = "${feign.issue-service.url:}")
public interface IssueServiceClient {

    @GetMapping("/api/issues/project/{projectId}")
    List<IssueDTO> getIssuesByProjectId(@PathVariable("projectId") Integer projectId);
}
