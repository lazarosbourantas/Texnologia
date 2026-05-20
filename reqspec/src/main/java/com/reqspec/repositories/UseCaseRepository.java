package com.reqspec.repositories;

import com.reqspec.domain.UseCase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UseCaseRepository extends JpaRepository<UseCase, Long> {

    List<UseCase> findByProjectId(Long projectId);

    Optional<UseCase> findByIdAndProjectId(Long id, Long projectId);
}
