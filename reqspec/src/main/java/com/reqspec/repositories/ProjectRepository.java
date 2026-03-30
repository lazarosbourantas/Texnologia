package com.reqspec.repositories;

import com.reqspec.domain.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Data Mapper for the {@link Project} entity.
 * Provides CRUD operations and owner-based queries.
 */
@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    /**
     * Finds all projects owned by a specific user.
     *
     * @param ownerId the ID of the project owner
     * @return list of projects belonging to the user
     */
    List<Project> findByOwnerId(Long ownerId);
}
