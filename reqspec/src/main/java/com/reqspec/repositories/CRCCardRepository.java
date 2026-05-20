package com.reqspec.repositories;

import com.reqspec.domain.CRCCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface CRCCardRepository extends JpaRepository<CRCCard, Long> {

    List<CRCCard> findByProjectId(Long projectId);

    Optional<CRCCard> findByIdAndProjectId(Long id, Long projectId);

    List<CRCCard> findByIdInAndProjectId(Collection<Long> ids, Long projectId);
}
