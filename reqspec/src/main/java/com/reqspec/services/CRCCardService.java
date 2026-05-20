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
 * Edw einai h logikh gia ta CRC cards tou project.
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
     * Fernoume ta CRC cards gia ena project.
     */
    public List<CRCCard> findCRCCardsByProject(Long projectId) {
        // Den fernoume ola ta cards, mono auta tou sugkekrimenou project.
        return crcCardRepository.findByProjectId(projectId);
    }

    /**
     * Psaxnei CRC card me id.
     *
     * @throws IllegalArgumentException an den vrethei card
     */
    public CRCCard findCRCCardById(Long id) {
        return crcCardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("CRC Card not found: " + id));
    }

    public CRCCard findCRCCardByIdAndProject(Long id, Long projectId) {
        return crcCardRepository.findByIdAndProjectId(id, projectId)
                .orElseThrow(() -> new IllegalArgumentException("CRC Card not found in project: " + id));
    }

    /**
     * Ftiaxnei neo CRC card sto project.
     */
    @Transactional
    public CRCCard createCRCCard(String className, String responsibilities,
                                  String collaborations, Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new IllegalArgumentException("Project not found: " + projectId));
        CRCCard card = new CRCCard(className, responsibilities, collaborations);
        // Edw denei to card me to project pou anoikse o xrhsths.
        card.setProject(project);
        return crcCardRepository.save(card);
    }

    /**
     * Allazei ta stoixeia tou CRC card.
     */
    @Transactional
    public CRCCard updateCRCCard(Long id, Long projectId, String className, String responsibilities,
                                  String collaborations) {
        CRCCard card = findCRCCardByIdAndProject(id, projectId);
        card.setClassName(className);
        card.setResponsibilities(responsibilities);
        card.setCollaborations(collaborations);
        return crcCardRepository.save(card);
    }

    /**
     * Prin diagrafei to card, to vgazei apo ta use cases.
     * Etsi den kollaei h vash me ta foreign keys.
     */
    @Transactional
    public void deleteCRCCard(Long id, Long projectId) {
        // Den xrhsimopoioume deleteById giati prepei prwta na kopoun oi sxeseis.
        CRCCard card = findCRCCardByIdAndProject(id, projectId);
        for (UseCase useCase : card.getUseCases()) {
            useCase.getCrcCards().remove(card);
        }
        card.getUseCases().clear();
        crcCardRepository.delete(card);
    }
}
