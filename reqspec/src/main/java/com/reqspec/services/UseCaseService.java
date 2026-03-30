package com.reqspec.services;

import com.reqspec.domain.Actor;
import com.reqspec.domain.CRCCard;
import com.reqspec.domain.Project;
import com.reqspec.domain.UseCase;
import com.reqspec.repositories.ActorRepository;
import com.reqspec.repositories.CRCCardRepository;
import com.reqspec.repositories.ProjectRepository;
import com.reqspec.repositories.UseCaseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * Service Layer for use case management within a project.
 * Handles creation, update, deletion, and actor/CRC-card linking.
 */
@Service
public class UseCaseService {

    private final UseCaseRepository useCaseRepository;
    private final ProjectRepository projectRepository;
    private final ActorRepository actorRepository;
    private final CRCCardRepository crcCardRepository;

    public UseCaseService(UseCaseRepository useCaseRepository,
                          ProjectRepository projectRepository,
                          ActorRepository actorRepository,
                          CRCCardRepository crcCardRepository) {
        this.useCaseRepository = useCaseRepository;
        this.projectRepository = projectRepository;
        this.actorRepository = actorRepository;
        this.crcCardRepository = crcCardRepository;
    }

    /**
     * Returns all use cases belonging to the specified project.
     */
    public List<UseCase> findUseCasesByProject(Long projectId) {
        return useCaseRepository.findByProjectId(projectId);
    }

    /**
     * Finds a use case by its ID.
     *
     * @throws IllegalArgumentException if use case does not exist
     */
    public UseCase findUseCaseById(Long id) {
        return useCaseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Use case not found: " + id));
    }

    /**
     * Creates and persists a new use case, optionally assigning actors.
     */
    @Transactional
    public UseCase createUseCase(String title, String preconditions, String mainFlow,
                                  String alternativeFlow, String postconditions,
                                  Long projectId, List<Long> actorIds) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new IllegalArgumentException("Project not found: " + projectId));
        UseCase useCase = new UseCase(title);
        useCase.setPreconditions(preconditions);
        useCase.setMainFlow(mainFlow);
        useCase.setAlternativeFlow(alternativeFlow);
        useCase.setPostconditions(postconditions);
        useCase.setProject(project);
        if (actorIds != null && !actorIds.isEmpty()) {
            List<Actor> actors = actorRepository.findAllById(actorIds);
            useCase.setActors(new ArrayList<>(actors));
        }
        return useCaseRepository.save(useCase);
    }

    /**
     * Updates all fields of an existing use case and replaces its actor and CRC card assignments.
     */
    @Transactional
    public UseCase updateUseCase(Long id, String title, String preconditions, String mainFlow,
                                  String alternativeFlow, String postconditions,
                                  List<Long> actorIds, List<Long> crcCardIds) {
        UseCase useCase = findUseCaseById(id);
        useCase.setTitle(title);
        useCase.setPreconditions(preconditions);
        useCase.setMainFlow(mainFlow);
        useCase.setAlternativeFlow(alternativeFlow);
        useCase.setPostconditions(postconditions);

        List<Actor> actors = (actorIds != null && !actorIds.isEmpty())
                ? actorRepository.findAllById(actorIds)
                : new ArrayList<>();
        useCase.setActors(new ArrayList<>(actors));

        List<CRCCard> crcCards = (crcCardIds != null && !crcCardIds.isEmpty())
                ? crcCardRepository.findAllById(crcCardIds)
                : new ArrayList<>();
        useCase.setCrcCards(new ArrayList<>(crcCards));

        return useCaseRepository.save(useCase);
    }

    /**
     * Deletes a use case by its ID.
     */
    @Transactional
    public void deleteUseCase(Long id) {
        useCaseRepository.deleteById(id);
    }
}
