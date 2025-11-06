package com.amelework.wellness.eventservice;

import com.amelework.wellness.eventservice.entity.Event;
import com.amelework.wellness.eventservice.repository.EventRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@Testcontainers
@SpringBootTest
class EventServiceApplicationTests {

    @Container
    public static PostgreSQLContainer<?> postgresContainer = new PostgreSQLContainer<>("postgres:15")
            .withDatabaseName("eventdb")
            .withUsername("postgres")
            .withPassword("postgres");

    @DynamicPropertySource
    static void overrideProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgresContainer::getJdbcUrl);
        registry.add("spring.datasource.username", postgresContainer::getUsername);
        registry.add("spring.datasource.password", postgresContainer::getPassword);
    }

    @Autowired
    private EventRepository eventRepository;

    @Test
    void testCreateAndFindEvent() {
        Event event = new Event();
        event.setTitle("Yoga Workshop");
        event.setDescription("Morning yoga session");
        event.setDate(LocalDate.of(2025, 11, 10));
        event.setLocation("Room A");
        event.setCapacity(20);

        eventRepository.save(event);

        Event found = eventRepository.findAll().get(0);
        assertThat(found.getTitle()).isEqualTo("Yoga Workshop");
    }
}
