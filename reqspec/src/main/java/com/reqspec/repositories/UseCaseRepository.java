package com.reqspec.repositories;

import com.reqspec.domain.UseCase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Data Mapper for the {@link UseCase} entity.
 * Provides CRUD operations and project-based queries.
 */
@Repository
public interface UseCaseRepository extends JpaRepository<UseCase, Long> {

    /**
     * Finds all use cases belonging to a specific project.
     *
     * @param projectId the ID of the project
     * @return list of use cases in the project
     */
    List<UseCase> findByProjectId(Long projectId);
}
