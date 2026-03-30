package com.reqspec.services;

import com.reqspec.domain.Project;
import com.reqspec.domain.User;
import com.reqspec.repositories.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service Layer for project management.
 * Handles creation, retrieval, and deletion of projects.
 */
@Service
public class ProjectsService {

    private final ProjectRepository projectRepository;

    public ProjectsService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    /**
     * Returns all projects owned by the specified user.
     */
    public List<Project> findProjectsByOwner(Long ownerId) {
        return projectRepository.findByOwnerId(ownerId);
    }

    /**
     * Creates and persists a new project for the given owner.
     */
    @Transactional
    public Project createProject(String name, String description, User owner) {
        Project project = new Project(name, description);
        project.setOwner(owner);
        return projectRepository.save(project);
    }

    /**
     * Finds a project by its ID.
     *
     * @throws IllegalArgumentException if project does not exist
     */
    public Project findProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Project not found: " + id));
    }

    /**
     * Deletes a project and all its associated entities (via cascade).
     */
    @Transactional
    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }

    /**
     * Returns true if the given username is the owner of the project.
     */
    public boolean isOwner(Long projectId, String username) {
        Project project = findProjectById(projectId);
        return project.getOwner().getUsername().equals(username);
    }
}
