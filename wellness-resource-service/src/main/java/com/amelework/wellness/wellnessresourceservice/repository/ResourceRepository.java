package com.amelework.wellness.wellnessresourceservice.repository;

import com.amelework.wellness.wellnessresourceservice.entity.Resource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, UUID> {

    // Find resources by category
    List<Resource> findByCategory(String category);

    // Find resources by keyword in title or description
    List<Resource> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String titleKeyword, String descKeyword);
}

