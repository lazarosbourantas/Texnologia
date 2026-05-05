package com.reqspec.repositories;

import com.reqspec.domain.Actor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository gia actors.
 * To Spring Data ftiaxnei mono tou ta vasika CRUD.
 */
@Repository
public interface ActorRepository extends JpaRepository<Actor, Long> {

    /**
     * Fernei actors pou anhkoun se ena project.
     *
     * @param projectId id tou project
     * @return lista me actors tou project
     */
    // To onoma findByProjectId ginetai query apo to Spring Data.
    List<Actor> findByProjectId(Long projectId);
}
