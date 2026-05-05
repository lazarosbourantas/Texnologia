package com.reqspec.repositories;

import com.reqspec.domain.UseCase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository gia use cases.
 * To xrhsimopoioume gia project-based anazhthseis.
 */
@Repository
public interface UseCaseRepository extends JpaRepository<UseCase, Long> {

    /**
     * Fernei use cases pou anhkoun se ena project.
     *
     * @param projectId id tou project
     * @return lista me use cases tou project
     */
    // Derived query: to Spring Data ftiaxnei SQL apo to method name.
    List<UseCase> findByProjectId(Long projectId);
}
