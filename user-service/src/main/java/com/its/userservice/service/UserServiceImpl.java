package com.its.userservice.service;

import com.its.userservice.dto.IssueDTO;
import com.its.userservice.entity.User;
import com.its.userservice.exception.ResourceNotFoundException;
import com.its.userservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${issue.service.url}")
    private String issueServiceUrl;

    @Override
    public User createUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("Email already registered: " + user.getEmail());
        }
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Integer userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
    }

    @Override
    public Map<String, Object> login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("No user found with email: " + email));
        if (!user.getPassword().equals(password)) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", "Login successful");
        response.put("userId", user.getUserId());
        response.put("name", user.getName());
        response.put("role", user.getRole());
        return response;
    }

    @Override
    public List<IssueDTO> getIssuesByUserId(Integer userId) {
        getUserById(userId);
        String url = issueServiceUrl + "/api/issues/assignee/" + userId;
        ResponseEntity<List<IssueDTO>> response = restTemplate.exchange(
                url, HttpMethod.GET, null,
                new ParameterizedTypeReference<List<IssueDTO>>() {});
        return response.getBody();
    }

    @Override
    public List<IssueDTO> getIssuesByUsername(String username) {
        User user = userRepository.findByName(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with name: " + username));
        return getIssuesByUserId(user.getUserId());
    }
}
