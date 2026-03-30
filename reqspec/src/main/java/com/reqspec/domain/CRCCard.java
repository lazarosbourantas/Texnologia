package com.reqspec.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a CRC (Class-Responsibility-Collaboration) card
 * used for domain model analysis. Each card specifies a class name,
 * its responsibilities, and the classes with which it collaborates.
 */
@Entity
@Table(name = "crc_cards")
public class CRCCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String className;

    @Column(length = 4000)
    private String responsibilities;

    @Column(length = 4000)
    private String collaborations;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @ManyToMany(mappedBy = "crcCards", fetch = FetchType.LAZY)
    private List<UseCase> useCases = new ArrayList<>();

    /**
     * Default constructor required by JPA.
     */
    public CRCCard() {
    }

    /**
     * Constructs a new CRCCard with the specified class name,
     * responsibilities, and collaborations.
     *
     * @param className       the name of the class this card represents
     * @param responsibilities the responsibilities of the class
     * @param collaborations   the classes this class collaborates with
     */
    public CRCCard(String className, String responsibilities, String collaborations) {
        this.className = className;
        this.responsibilities = responsibilities;
        this.collaborations = collaborations;
    }

    // --- Getters and Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getResponsibilities() {
        return responsibilities;
    }

    public void setResponsibilities(String responsibilities) {
        this.responsibilities = responsibilities;
    }

    public String getCollaborations() {
        return collaborations;
    }

    public void setCollaborations(String collaborations) {
        this.collaborations = collaborations;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public List<UseCase> getUseCases() {
        return useCases;
    }

    public void setUseCases(List<UseCase> useCases) {
        this.useCases = useCases;
    }
}
