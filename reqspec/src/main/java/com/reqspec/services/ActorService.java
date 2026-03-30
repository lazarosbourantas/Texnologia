package com.reqspec.services;

import com.reqspec.domain.Actor;
import com.reqspec.domain.Project;
import com.reqspec.domain.UseCase;
import com.reqspec.repositories.ActorRepository;
import com.reqspec.repositories.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service Layer for actor management within a project.
 */
@Service
public class ActorService {

    private final ActorRepository actorRepository;
    private final ProjectRepository projectRepository;

    public ActorService(ActorRepository actorRepository, ProjectRepository projectRepository) {
        this.actorRepository = actorRepository;
        this.projectRepository = projectRepository;
    }

    /**
     * Returns all actors belonging to the specified project.
     */
    public List<Actor> findActorsByProject(Long projectId) {
        return actorRepository.findByProjectId(projectId);
    }

    /**
     * Finds an actor by its ID.
     *
     * @throws IllegalArgumentException if actor does not exist
     */
    public Actor findActorById(Long id) {
        return actorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Actor not found: " + id));
    }

    /**
     * Creates and persists a new actor within the given project.
     */
    @Transactional
    public Actor createActor(String name, String description, Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new IllegalArgumentException("Project not found: " + projectId));
        Actor actor = new Actor(name, description);
        actor.setProject(project);
        return actorRepository.save(actor);
    }

    /**
     * Updates the name and description of an existing actor.
     */
    @Transactional
    public Actor updateActor(Long id, String name, String description) {
        Actor actor = findActorById(id);
        actor.setName(name);
        actor.setDescription(description);
        return actorRepository.save(actor);
    }

    /**
     * Deletes an actor, removing it from all associated use cases first
     * to avoid foreign key constraint violations.
     */
    @Transactional
    public void deleteActor(Long id) {
        Actor actor = actorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Actor not found: " + id));
        for (UseCase useCase : actor.getUseCases()) {
            useCase.getActors().remove(actor);
        }
        actor.getUseCases().clear();
        actorRepository.delete(actor);
    }
}
