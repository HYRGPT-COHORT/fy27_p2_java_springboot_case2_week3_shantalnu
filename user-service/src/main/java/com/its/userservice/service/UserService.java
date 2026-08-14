package com.its.userservice.service;

import com.its.userservice.dto.IssueDTO;
import com.its.userservice.entity.User;

import java.util.List;
import java.util.Map;

public interface UserService {
    User createUser(User user);
    List<User> getAllUsers();
    User getUserById(Integer userId);
    Map<String, Object> login(String email, String password);
    List<IssueDTO> getIssuesByUserId(Integer userId);
    List<IssueDTO> getIssuesByUsername(String username);
}
