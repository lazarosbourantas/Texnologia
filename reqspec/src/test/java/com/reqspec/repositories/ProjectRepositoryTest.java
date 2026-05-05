package com.reqspec.repositories;

import com.reqspec.domain.Project;
import com.reqspec.domain.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Repository tests me H2 vash sth mnhmh.
 * Edw elegxoume oti ta queries gia projects douleuoun.
 */
@DataJpaTest
@ActiveProfiles("test")
class ProjectRepositoryTest {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    private User owner;

    @BeforeEach
    void setUp() {
        // Prwta swzoume owner giati ta projects ton xreiazontai.
        owner = new User("alice", "pass", "alice@example.com", "Alice");
        userRepository.save(owner);

        // Ftiaxnoume duo projects gia ton idio owner gia na testarei to filter.
        Project p1 = new Project("Project Alpha", "First project");
        p1.setOwner(owner);
        Project p2 = new Project("Project Beta", "Second project");
        p2.setOwner(owner);
        projectRepository.saveAll(List.of(p1, p2));
    }

    @Test
    void findByOwnerId_returnsAllProjectsForOwner() {
        // To query prepei na gurisei mono ta projects tou owner.
        List<Project> projects = projectRepository.findByOwnerId(owner.getId());
        assertThat(projects).hasSize(2);
        assertThat(projects).extracting(Project::getName)
                .containsExactlyInAnyOrder("Project Alpha", "Project Beta");
    }

    @Test
    void findByOwnerId_returnsEmptyListForUnknownOwner() {
        // Gia owner pou den uparxei, perimenoume adeia lista kai oxi error.
        List<Project> projects = projectRepository.findByOwnerId(9999L);
        assertThat(projects).isEmpty();
    }
}
