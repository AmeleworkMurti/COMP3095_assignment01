package com.amelework.wellness.wellnessresourceservice.controller;

import com.amelework.wellness.wellnessresourceservice.entity.Resource;
import com.amelework.wellness.wellnessresourceservice.service.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/resources")
public class ResourceController {

    private final ResourceService service;

    @Autowired
    public ResourceController(ResourceService service) {
        this.service = service;
    }

    // --- GET /resources ---
    @GetMapping
    public List<Resource> getAllResources(@RequestParam(required = false) String category,
                                          @RequestParam(required = false) String keyword) {
        if (category != null) {
            return service.getResourcesByCategory(category);
        } else if (keyword != null) {
            return service.searchResources(keyword);
        } else {
            return service.getAllResources();
        }
    }

    // --- GET /resources/{id} ---
    @GetMapping("/{id}")
    public ResponseEntity<Resource> getResourceById(@PathVariable UUID id) {
        return service.getResourceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // --- POST /resources ---
    @PostMapping
    public Resource createResource(@RequestBody Resource resource) {
        return service.createResource(resource);
    }

    // --- PUT /resources/{id} ---
    @PutMapping("/{id}")
    public ResponseEntity<Resource> updateResource(@PathVariable UUID id, @RequestBody Resource resource) {
        return service.getResourceById(id)
                .map(existing -> {
                    resource.setId(id);
                    return ResponseEntity.ok(service.updateResource(resource));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // --- DELETE /resources/{id} ---
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResource(@PathVariable UUID id) {
        return service.getResourceById(id)
                .map(existing -> {
                    service.deleteResource(id);
                    ResponseEntity<Void> response = ResponseEntity.noContent().build();
                    return response;
                })
                .orElse(ResponseEntity.notFound().build());
    }
    @GetMapping("/category/{category}")
    public List<Resource> getResourcesByCategoryPath(@PathVariable String category) {
        return service.getResourcesByCategory(category);
    }

}

