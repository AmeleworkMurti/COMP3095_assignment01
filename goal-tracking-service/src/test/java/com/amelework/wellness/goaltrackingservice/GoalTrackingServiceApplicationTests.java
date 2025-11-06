/*
package com.amelework.wellness.goaltrackingservice;

import com.amelework.wellness.goaltrackingservice.entity.Goal;
import com.amelework.wellness.goaltrackingservice.repository.GoalRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
@SpringBootTest
class GoalTrackingServiceApplicationTests {

	@Container
	static MongoDBContainer mongoContainer = new MongoDBContainer("mongo:6.0");

	@DynamicPropertySource
	static void setMongoDbProperties(DynamicPropertyRegistry registry) {
		registry.add("spring.data.mongodb.uri", mongoContainer::getReplicaSetUrl);
	}

	@Autowired
	private GoalRepository goalRepository;

	@Test
	void testCreateAndRetrieveGoal() {
		Goal goal = new Goal();
		goal.setTitle("Morning Run");
		goal.setDescription("Run 5km every day");
		goal.setCategory("Fitness");
		goal.setTargetDate(LocalDate.of(2025, 11, 30));
		goalRepository.save(goal);

		Goal found = goalRepository.findAll().get(0);
		assertThat(found.getTitle()).isEqualTo("Morning Run");
	}
}
*/