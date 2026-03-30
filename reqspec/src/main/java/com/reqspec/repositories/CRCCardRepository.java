package com.reqspec.repositories;

import com.reqspec.domain.CRCCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Data Mapper for the {@link CRCCard} entity.
 * Provides CRUD operations and project-based queries.
 */
@Repository
public interface CRCCardRepository extends JpaRepository<CRCCard, Long> {

    /**
     * Finds all CRC cards belonging to a specific project.
     *
     * @param projectId the ID of the project
     * @return list of CRC cards in the project
     */
    List<CRCCard> findByProjectId(Long projectId);
}
