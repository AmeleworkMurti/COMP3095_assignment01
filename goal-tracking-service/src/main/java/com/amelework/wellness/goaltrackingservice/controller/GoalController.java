package com.amelework.wellness.goaltrackingservice.controller;

import com.amelework.wellness.goaltrackingservice.dto.ResourceDTO;
import com.amelework.wellness.goaltrackingservice.entity.Goal;
import com.amelework.wellness.goaltrackingservice.service.GoalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/goals")
public class GoalController {

    @Autowired
    private GoalService goalService;

    // Create a new goal
    @PostMapping
    public ResponseEntity<Goal> createGoal(@RequestBody Goal goal) {
        Goal savedGoal = goalService.createGoal(goal);
        return ResponseEntity.ok(savedGoal);
    }

    // Get all goals
    @GetMapping
    public ResponseEntity<List<Goal>> getAllGoals() {
        return ResponseEntity.ok(goalService.getAllGoals());
    }

    // Get goal by ID
    @GetMapping("/{id}")
    public ResponseEntity<Goal> getGoalById(@PathVariable String id) {
        Optional<Goal> goal = goalService.getGoalById(id);
        return goal.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update a goal
    @PutMapping("/{id}")
    public ResponseEntity<Goal> updateGoal(@PathVariable String id, @RequestBody Goal goal) {
        goal.setGoalId(id);
        Goal updatedGoal = goalService.updateGoal(goal);
        return ResponseEntity.ok(updatedGoal);
    }

    // Delete a goal
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGoal(@PathVariable String id) {
        goalService.deleteGoal(id);
        return ResponseEntity.noContent().build();
    }

    // Get suggested resources for a goal
    @GetMapping("/{id}/resources")
    public ResponseEntity<List<ResourceDTO>> getResourcesForGoal(@PathVariable String id) {
        Optional<Goal> goalOpt = goalService.getGoalById(id);
        if (goalOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        String category = goalOpt.get().getCategory(); // assuming Goal has a category field
        List<ResourceDTO> resources = goalService.getResourcesForGoalCategory(category);
        return ResponseEntity.ok(resources);
    }






}

