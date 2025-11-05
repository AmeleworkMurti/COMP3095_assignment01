package com.amelework.wellness.goaltrackingservice.service;

import com.amelework.wellness.goaltrackingservice.entity.Goal;
import com.amelework.wellness.goaltrackingservice.repository.GoalRepository;
import com.amelework.wellness.goaltrackingservice.dto.ResourceDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.Optional;
import java.util.Arrays;

@Service
public class GoalService {

    @Autowired
    private GoalRepository goalRepository;

    @Autowired
    private RestTemplate restTemplate;

    private final String RESOURCE_SERVICE_URL = "http://wellness-resource-service:8081/api/resources"; // wellness-resource-service base URL

    // Step 2: Add RestTemplate bean (can also go in a separate config class)
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    // Step 3: Method to fetch resources for a goal category
    public List<ResourceDTO> getResourcesForGoalCategory(String category) {
        String url = RESOURCE_SERVICE_URL + "/category/" + category; // assuming wellness-resource-service has this endpoint
        ResourceDTO[] resources = restTemplate.getForObject(url, ResourceDTO[].class);
        return Arrays.asList(resources);
    }

    // Create a new goal
    public Goal createGoal(Goal goal) {
        return goalRepository.save(goal);
    }

    // Retrieve all goals
    public List<Goal> getAllGoals() {
        return goalRepository.findAll();
    }

    // Retrieve goal by ID
    public Optional<Goal> getGoalById(String id) {
        return goalRepository.findById(id);
    }

    // Update goal
    public Goal updateGoal(Goal goal) {
        return goalRepository.save(goal);
    }

    // Delete goal
    public void deleteGoal(String id) {
        goalRepository.deleteById(id);
    }
}
