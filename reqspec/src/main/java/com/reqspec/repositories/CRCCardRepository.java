package com.reqspec.repositories;

import com.reqspec.domain.CRCCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository gia CRC cards.
 * Krataei queries pou xreiazontai ana project.
 */
@Repository
public interface CRCCardRepository extends JpaRepository<CRCCard, Long> {

    /**
     * Fernei CRC cards gia ena project.
     *
     * @param projectId id tou project
     * @return lista me CRC cards tou project
     */
    // To Spring Data katalavainei to projectId apo to onoma ths methodou.
    List<CRCCard> findByProjectId(Long projectId);
}
