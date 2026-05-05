package com.reqspec.services;

import com.reqspec.domain.Project;
import com.reqspec.domain.User;
import com.reqspec.repositories.ProjectRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests gia ProjectsService me mocked repository.
 */
@ExtendWith(MockitoExtension.class)
class ProjectsServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @InjectMocks
    private ProjectsService projectsService;

    private User owner;
    private Project project;

    @BeforeEach
    void setUp() {
        // Koino project kai owner gia ta service tests.
        owner = new User("alice", "pass", "alice@test.com", "Alice");
        project = new Project("Alpha", "First project");
        project.setOwner(owner);
    }

    @Test
    void findProjectsByOwner_returnsList() {
        // To repository einai mock, opote tou leme ti na gurisei.
        when(projectRepository.findByOwnerId(1L)).thenReturn(List.of(project));

        List<Project> result = projectsService.findProjectsByOwner(1L);

        // Elegxoume oti to service epistrefei th lista opws thn phre.
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Alpha");
    }

    @Test
    void createProject_persistsWithOwner() {
        // To save gurnaei to idio object gia na doume ti gemise to service.
        when(projectRepository.save(any(Project.class))).thenAnswer(inv -> inv.getArgument(0));

        Project created = projectsService.createProject("Beta", "desc", owner);

        assertThat(created.getName()).isEqualTo("Beta");
        assertThat(created.getOwner()).isEqualTo(owner);
        verify(projectRepository).save(any(Project.class));
    }

    @Test
    void findProjectById_returnsProjectWhenExists() {
        when(projectRepository.findById(1L)).thenReturn(Optional.of(project));

        Project found = projectsService.findProjectById(1L);

        assertThat(found.getName()).isEqualTo("Alpha");
    }

    @Test
    void findProjectById_throwsWhenNotFound() {
        // Empty Optional apo repository simainei oti to service prepei na petaksei error.
        when(projectRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> projectsService.findProjectById(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Project not found");
    }

    @Test
    void deleteProject_callsRepository() {
        projectsService.deleteProject(1L);
        verify(projectRepository).deleteById(1L);
    }

    @Test
    void isOwner_returnsTrueForCorrectOwner() {
        when(projectRepository.findById(1L)).thenReturn(Optional.of(project));

        assertThat(projectsService.isOwner(1L, "alice")).isTrue();
    }

    @Test
    void isOwner_returnsFalseForWrongUser() {
        // To project uparxei alla o username den tairiazei me ton owner.
        when(projectRepository.findById(1L)).thenReturn(Optional.of(project));

        assertThat(projectsService.isOwner(1L, "bob")).isFalse();
    }
}
