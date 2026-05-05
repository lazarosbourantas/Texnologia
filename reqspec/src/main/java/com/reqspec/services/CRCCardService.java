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
        // An den vrethei card, stamataei edw me error.
        return crcCardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("CRC Card not found: " + id));
    }

    /**
     * Ftiaxnei neo CRC card sto project.
     */
    @Transactional
    public CRCCard createCRCCard(String className, String responsibilities,
                                  String collaborations, Long projectId) {
        // Prwta vriskoume to project gia na mhn meinei card xwris owner project.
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
    public CRCCard updateCRCCard(Long id, String className, String responsibilities,
                                  String collaborations) {
        // Pairnoume to uparxon card kai meta allazoume mono ta pedia ths formas.
        CRCCard card = findCRCCardById(id);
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
    public void deleteCRCCard(Long id) {
        // Den xrhsimopoioume deleteById giati prepei prwta na kopoun oi sxeseis.
        CRCCard card = crcCardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("CRC Card not found: " + id));
        // To card mporei na einai se polla use cases, opote to bgazoume apo ola.
        for (UseCase useCase : card.getUseCases()) {
            useCase.getCrcCards().remove(card);
        }
        // Katharizoume kai thn alli meria ths sxeshs prin th diagrafh.
        card.getUseCases().clear();
        // Twra pou den exei sxeseis, mporei na diagraftei kathara.
        crcCardRepository.delete(card);
    }
}
