package com.reqspec.repositories;

import com.reqspec.domain.Actor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface ActorRepository extends JpaRepository<Actor, Long> {

    List<Actor> findByProjectId(Long projectId);

    Optional<Actor> findByIdAndProjectId(Long id, Long projectId);

    List<Actor> findByIdInAndProjectId(Collection<Long> ids, Long projectId);
}
