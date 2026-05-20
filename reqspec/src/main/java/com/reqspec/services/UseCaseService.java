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
import java.util.LinkedHashSet;
import java.util.List;

/**
 * Edw einai h logikh gia ta use cases tou project.
 * Krataei kai tis sxeseis me actors kai CRC cards.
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
     * Fernoume ta use cases gia ena project.
     */
    public List<UseCase> findUseCasesByProject(Long projectId) {
        return useCaseRepository.findByProjectId(projectId);
    }

    /**
     * Psaxnei use case me id.
     *
     * @throws IllegalArgumentException an den vrethei use case
     */
    public UseCase findUseCaseById(Long id) {
        // An den uparxei, to stamataei edw me error.
        return useCaseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Use case not found: " + id));
    }

    public UseCase findUseCaseByIdAndProject(Long id, Long projectId) {
        return useCaseRepository.findByIdAndProjectId(id, projectId)
                .orElseThrow(() -> new IllegalArgumentException("Use case not found in project: " + id));
    }

    /**
     * Ftiaxnei neo use case kai an exei actors tous vazei.
     */
    @Transactional
    public UseCase createUseCase(String title, String preconditions, String mainFlow,
                                  String alternativeFlow, String postconditions,
                                  Long projectId, List<Long> actorIds) {
        // Prwta vriskoume to project gia na mpei swsta to use case.
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new IllegalArgumentException("Project not found: " + projectId));
        UseCase useCase = new UseCase(title);
        useCase.setPreconditions(preconditions);
        useCase.setMainFlow(mainFlow);
        useCase.setAlternativeFlow(alternativeFlow);
        useCase.setPostconditions(postconditions);
        useCase.setProject(project);
        useCase.setActors(loadActorsForProject(actorIds, projectId));
        return useCaseRepository.save(useCase);
    }

    /**
     * Allazei ta stoixeia kai ksana-vazei actors kai CRC cards.
     */
    @Transactional
    public UseCase updateUseCase(Long id, Long projectId, String title, String preconditions, String mainFlow,
                                  String alternativeFlow, String postconditions,
                                  List<Long> actorIds, List<Long> crcCardIds) {
        UseCase useCase = findUseCaseByIdAndProject(id, projectId);
        useCase.setTitle(title);
        useCase.setPreconditions(preconditions);
        useCase.setMainFlow(mainFlow);
        useCase.setAlternativeFlow(alternativeFlow);
        useCase.setPostconditions(postconditions);

        // Edw kanoume replace tous actors, oxi prosthikh panw stous palious.
        useCase.setActors(loadActorsForProject(actorIds, projectId));

        // To idio kai gia ta CRC cards, adeia list an den dialeksei kati o xrhsths.
        useCase.setCrcCards(loadCRCCardsForProject(crcCardIds, projectId));

        return useCaseRepository.save(useCase);
    }

    private List<Actor> loadActorsForProject(List<Long> actorIds, Long projectId) {
        if (actorIds == null || actorIds.isEmpty()) {
            return new ArrayList<>();
        }
        List<Long> requestedIds = new ArrayList<>(new LinkedHashSet<>(actorIds));
        // Fortwnoume me id kai projectId gia na mhn sundethei actor apo allo project.
        List<Actor> actors = actorRepository.findByIdInAndProjectId(requestedIds, projectId);
        if (actors.size() != requestedIds.size()) {
            throw new IllegalArgumentException("Some actors were not found in project: " + projectId);
        }
        return new ArrayList<>(actors);
    }

    private List<CRCCard> loadCRCCardsForProject(List<Long> crcCardIds, Long projectId) {
        if (crcCardIds == null || crcCardIds.isEmpty()) {
            return new ArrayList<>();
        }
        List<Long> requestedIds = new ArrayList<>(new LinkedHashSet<>(crcCardIds));
        // Kai ta CRC cards prepei na anhkoun sto idio project me to use case.
        List<CRCCard> crcCards = crcCardRepository.findByIdInAndProjectId(requestedIds, projectId);
        if (crcCards.size() != requestedIds.size()) {
            throw new IllegalArgumentException("Some CRC cards were not found in project: " + projectId);
        }
        return new ArrayList<>(crcCards);
    }

    /**
     * Diagrafh use case me vash to id.
     */
    @Transactional
    public void deleteUseCase(Long id, Long projectId) {
        UseCase useCase = findUseCaseByIdAndProject(id, projectId);
        useCaseRepository.delete(useCase);
    }
}
