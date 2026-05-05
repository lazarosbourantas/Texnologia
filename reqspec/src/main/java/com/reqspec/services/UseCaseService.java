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
        // Oi actors einai proairetikoi, opote tous vazoume mono an h list exei kati.
        if (actorIds != null && !actorIds.isEmpty()) {
            List<Actor> actors = actorRepository.findAllById(actorIds);
            useCase.setActors(new ArrayList<>(actors));
        }
        return useCaseRepository.save(useCase);
    }

    /**
     * Allazei ta stoixeia kai ksana-vazei actors kai CRC cards.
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

        // Edw kanoume replace tous actors, oxi prosthikh panw stous palious.
        List<Actor> actors = (actorIds != null && !actorIds.isEmpty())
                ? actorRepository.findAllById(actorIds)
                : new ArrayList<>();
        useCase.setActors(new ArrayList<>(actors));

        // To idio kai gia ta CRC cards, adeia list an den dialeksei kati o xrhsths.
        List<CRCCard> crcCards = (crcCardIds != null && !crcCardIds.isEmpty())
                ? crcCardRepository.findAllById(crcCardIds)
                : new ArrayList<>();
        useCase.setCrcCards(new ArrayList<>(crcCards));

        return useCaseRepository.save(useCase);
    }

    /**
     * Diagrafh use case me vash to id.
     */
    @Transactional
    public void deleteUseCase(Long id) {
        useCaseRepository.deleteById(id);
    }
}
