package com.amelework.wellness.wellnessresourceservice.service;

import com.amelework.wellness.wellnessresourceservice.entity.Resource;
import com.amelework.wellness.wellnessresourceservice.repository.ResourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ResourceService {

    private final ResourceRepository repository;

    @Autowired
    public ResourceService(ResourceRepository repository) {
        this.repository = repository;
    }


    // --- CRUD Operations ---

    @Cacheable(value = "resources")
    public List<Resource> getAllResources() {
        return repository.findAll();
    }

    @Cacheable(value = "resources", key = "#category")
    public List<Resource> getResourcesByCategory(String category) {
        return repository.findByCategory(category);
    }

    public List<Resource> searchResources(String keyword) {
        return repository.findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword);
    }

    @CachePut(value = "resources", key = "#resource.id")
    public Resource createResource(Resource resource) {
        return repository.save(resource);
    }

    @CachePut(value = "resources", key = "#resource.id")
    public Resource updateResource(Resource resource) {
        return repository.save(resource);
    }

    @CacheEvict(value = "resources", key = "#id")
    public void deleteResource(UUID id) {
        repository.deleteById(id);
    }

    public Optional<Resource> getResourceById(UUID id) {
        return repository.findById(id);
    }
}

