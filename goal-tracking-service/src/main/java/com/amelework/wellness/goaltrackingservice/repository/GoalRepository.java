package com.amelework.wellness.goaltrackingservice.repository;

import com.amelework.wellness.goaltrackingservice.entity.Goal;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface GoalRepository extends MongoRepository<Goal, String> {
    List<Goal> findByCategory(String category);
    List<Goal> findByStatus(String status);
}
