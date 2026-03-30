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
 * Integration tests for {@link ProjectRepository} using an in-memory H2 database.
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
        owner = new User("alice", "pass", "alice@example.com", "Alice");
        userRepository.save(owner);

        Project p1 = new Project("Project Alpha", "First project");
        p1.setOwner(owner);
        Project p2 = new Project("Project Beta", "Second project");
        p2.setOwner(owner);
        projectRepository.saveAll(List.of(p1, p2));
    }

    @Test
    void findByOwnerId_returnsAllProjectsForOwner() {
        List<Project> projects = projectRepository.findByOwnerId(owner.getId());
        assertThat(projects).hasSize(2);
        assertThat(projects).extracting(Project::getName)
                .containsExactlyInAnyOrder("Project Alpha", "Project Beta");
    }

    @Test
    void findByOwnerId_returnsEmptyListForUnknownOwner() {
        List<Project> projects = projectRepository.findByOwnerId(9999L);
        assertThat(projects).isEmpty();
    }
}
