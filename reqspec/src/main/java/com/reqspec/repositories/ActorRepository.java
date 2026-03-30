package com.reqspec.repositories;

import com.reqspec.domain.Actor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Data Mapper for the {@link Actor} entity.
 * Provides CRUD operations and project-based queries.
 */
@Repository
public interface ActorRepository extends JpaRepository<Actor, Long> {

    /**
     * Finds all actors belonging to a specific project.
     *
     * @param projectId the ID of the project
     * @return list of actors in the project
     */
    List<Actor> findByProjectId(Long projectId);
}
