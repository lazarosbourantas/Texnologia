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
 * Edw einai h logikh gia tous actors tou project.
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
     * Fernoume tous actors gia ena project.
     */
    public List<Actor> findActorsByProject(Long projectId) {
        // Filtrarei me project gia na mhn mperdeutoun actors apo alla projects.
        return actorRepository.findByProjectId(projectId);
    }

    /**
     * Psaxnei actor me id.
     *
     * @throws IllegalArgumentException an den vrethei actor
     */
    public Actor findActorById(Long id) {
        return actorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Actor not found: " + id));
    }

    public Actor findActorByIdAndProject(Long id, Long projectId) {
        return actorRepository.findByIdAndProjectId(id, projectId)
                .orElseThrow(() -> new IllegalArgumentException("Actor not found in project: " + id));
    }

    /**
     * Ftiaxnei neo actor sto project.
     */
    @Transactional
    public Actor createActor(String name, String description, Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new IllegalArgumentException("Project not found: " + projectId));
        Actor actor = new Actor(name, description);
        // O actor anhkei sto project pou douleuei twra o xrhsths.
        actor.setProject(project);
        return actorRepository.save(actor);
    }

    /**
     * Allazei onoma kai perigrafh tou actor.
     */
    @Transactional
    public Actor updateActor(Long id, Long projectId, String name, String description) {
        Actor actor = findActorByIdAndProject(id, projectId);
        actor.setName(name);
        actor.setDescription(description);
        return actorRepository.save(actor);
    }

    /**
     * Prin diagrafei ton actor, ton vgazei apo ta use cases.
     * Etsi den kollaei h vash me ta foreign keys.
     */
    @Transactional
    public void deleteActor(Long id, Long projectId) {
        // Den ton diagrafoume kateutheian giati mporei na ton exoun use cases.
        Actor actor = findActorByIdAndProject(id, projectId);
        for (UseCase useCase : actor.getUseCases()) {
            useCase.getActors().remove(actor);
        }
        actor.getUseCases().clear();
        actorRepository.delete(actor);
    }
}
