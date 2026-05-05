package com.reqspec.repositories;

import com.reqspec.domain.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository gia projects.
 * Xrhsimopoieitai gia queries me vash ton owner.
 */
@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    /**
     * Fernei ola ta projects enos xrhsth.
     *
     * @param ownerId id tou owner
     * @return lista me projects tou xrhsth
     */
    // To ownerId einai field mesa sto Project owner relation.
    List<Project> findByOwnerId(Long ownerId);
}
