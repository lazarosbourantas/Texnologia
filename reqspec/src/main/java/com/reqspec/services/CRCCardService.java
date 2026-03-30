package com.reqspec.services;

import com.reqspec.domain.CRCCard;
import com.reqspec.domain.Project;
import com.reqspec.domain.UseCase;
import com.reqspec.repositories.CRCCardRepository;
import com.reqspec.repositories.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service Layer for CRC Card management within a project.
 */
@Service
public class CRCCardService {

    private final CRCCardRepository crcCardRepository;
    private final ProjectRepository projectRepository;

    public CRCCardService(CRCCardRepository crcCardRepository, ProjectRepository projectRepository) {
        this.crcCardRepository = crcCardRepository;
        this.projectRepository = projectRepository;
    }

    /**
     * Returns all CRC cards belonging to the specified project.
     */
    public List<CRCCard> findCRCCardsByProject(Long projectId) {
        return crcCardRepository.findByProjectId(projectId);
    }

    /**
     * Finds a CRC card by its ID.
     *
     * @throws IllegalArgumentException if card does not exist
     */
    public CRCCard findCRCCardById(Long id) {
        return crcCardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("CRC Card not found: " + id));
    }

    /**
     * Creates and persists a new CRC card within the given project.
     */
    @Transactional
    public CRCCard createCRCCard(String className, String responsibilities,
                                  String collaborations, Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new IllegalArgumentException("Project not found: " + projectId));
        CRCCard card = new CRCCard(className, responsibilities, collaborations);
        card.setProject(project);
        return crcCardRepository.save(card);
    }

    /**
     * Updates the fields of an existing CRC card.
     */
    @Transactional
    public CRCCard updateCRCCard(Long id, String className, String responsibilities,
                                  String collaborations) {
        CRCCard card = findCRCCardById(id);
        card.setClassName(className);
        card.setResponsibilities(responsibilities);
        card.setCollaborations(collaborations);
        return crcCardRepository.save(card);
    }

    /**
     * Deletes a CRC card, removing it from all associated use cases first
     * to avoid foreign key constraint violations.
     */
    @Transactional
    public void deleteCRCCard(Long id) {
        CRCCard card = crcCardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("CRC Card not found: " + id));
        for (UseCase useCase : card.getUseCases()) {
            useCase.getCrcCards().remove(card);
        }
        card.getUseCases().clear();
        crcCardRepository.delete(card);
    }
}
