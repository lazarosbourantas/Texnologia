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
        // An den uparxei actor, petame error apo edw.
        return actorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Actor not found: " + id));
    }

    /**
     * Ftiaxnei neo actor sto project.
     */
    @Transactional
    public Actor createActor(String name, String description, Long projectId) {
        // O actor prepei na sundethei me project prin swthei.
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
    public Actor updateActor(Long id, String name, String description) {
        // Vriskoume ton palio actor kai allazoume ta pedia ths formas.
        Actor actor = findActorById(id);
        actor.setName(name);
        actor.setDescription(description);
        return actorRepository.save(actor);
    }

    /**
     * Prin diagrafei ton actor, ton vgazei apo ta use cases.
     * Etsi den kollaei h vash me ta foreign keys.
     */
    @Transactional
    public void deleteActor(Long id) {
        // Den ton diagrafoume kateutheian giati mporei na ton exoun use cases.
        Actor actor = actorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Actor not found: " + id));
        // Vgazoume ton actor apo kathe use case pou ton xrhsimopoiei.
        for (UseCase useCase : actor.getUseCases()) {
            useCase.getActors().remove(actor);
        }
        // Katharizei kai h lista tou actor gia na mh meinoun palies sxeseis.
        actor.getUseCases().clear();
        // Meta ton katharismo twn sxesewn ginetai h kanonikh diagrafh.
        actorRepository.delete(actor);
    }
}
