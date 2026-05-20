package com.reqspec.services;

import com.reqspec.domain.Actor;
import com.reqspec.domain.CRCCard;
import com.reqspec.domain.Project;
import com.reqspec.domain.UseCase;
import com.reqspec.domain.User;
import com.reqspec.repositories.ActorRepository;
import com.reqspec.repositories.CRCCardRepository;
import com.reqspec.repositories.ProjectRepository;
import com.reqspec.repositories.UseCaseRepository;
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

@ExtendWith(MockitoExtension.class)
class UseCaseServiceTest {

    @Mock
    private UseCaseRepository useCaseRepository;

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private ActorRepository actorRepository;

    @Mock
    private CRCCardRepository crcCardRepository;

    @InjectMocks
    private UseCaseService useCaseService;

    private Project project;
    private UseCase useCase;

    @BeforeEach
    void setUp() {
        User owner = new User("alice", "pass", "alice@test.com", "Alice");
        project = new Project("Alpha", "desc");
        project.setOwner(owner);

        useCase = new UseCase("Login");
        useCase.setPreconditions("User not logged in");
        useCase.setMainFlow("1. Enter credentials\n2. Submit");
        useCase.setPostconditions("User is authenticated");
        useCase.setProject(project);
    }

    @Test
    void createUseCase_persistsWithProject() {
        when(projectRepository.findById(1L)).thenReturn(Optional.of(project));
        when(useCaseRepository.save(any(UseCase.class))).thenAnswer(inv -> inv.getArgument(0));

        UseCase created = useCaseService.createUseCase("Login", "pre", "main", "alt", "post",
                1L, List.of());

        assertThat(created.getTitle()).isEqualTo("Login");
        // Shmantiko na sundethei me to project pou zhththike.
        assertThat(created.getProject()).isEqualTo(project);
        verify(useCaseRepository).save(any(UseCase.class));
    }

    @Test
    void createUseCase_loadsActorsOnlyFromSameProject() {
        Actor actor = new Actor("Customer", "Uses the system");
        actor.setId(10L);
        actor.setProject(project);
        when(projectRepository.findById(1L)).thenReturn(Optional.of(project));
        when(actorRepository.findByIdInAndProjectId(List.of(10L), 1L)).thenReturn(List.of(actor));
        when(useCaseRepository.save(any(UseCase.class))).thenAnswer(inv -> inv.getArgument(0));

        UseCase created = useCaseService.createUseCase("Login", "pre", "main", "alt", "post",
                1L, List.of(10L));

        assertThat(created.getActors()).containsExactly(actor);
    }

    @Test
    void createUseCase_throwsWhenActorIsOutsideProject() {
        Actor actor = new Actor("Customer", "Uses the system");
        actor.setId(10L);
        actor.setProject(project);
        when(projectRepository.findById(1L)).thenReturn(Optional.of(project));
        when(actorRepository.findByIdInAndProjectId(List.of(10L, 11L), 1L)).thenReturn(List.of(actor));

        assertThatThrownBy(() -> useCaseService.createUseCase("Login", "pre", "main", "alt", "post",
                1L, List.of(10L, 11L)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("actors");
    }

    @Test
    void createUseCase_throwsWhenProjectNotFound() {
        // Xwris project den prepei na swthei kainourio use case.
        when(projectRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> useCaseService.createUseCase("UC", null, null, null, null,
                99L, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Project not found");
    }

    @Test
    void findUseCasesByProject_returnsList() {
        when(useCaseRepository.findByProjectId(1L)).thenReturn(List.of(useCase));

        List<UseCase> result = useCaseService.findUseCasesByProject(1L);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("Login");
    }

    @Test
    void updateUseCase_loadsActorsAndCRCCardsOnlyFromSameProject() {
        Actor actor = new Actor("Customer", "Uses the system");
        actor.setId(10L);
        actor.setProject(project);
        CRCCard card = new CRCCard("LoginController", "Handle login", "UserService");
        card.setId(20L);
        card.setProject(project);
        when(useCaseRepository.findByIdAndProjectId(1L, 2L)).thenReturn(Optional.of(useCase));
        when(actorRepository.findByIdInAndProjectId(List.of(10L), 2L)).thenReturn(List.of(actor));
        when(crcCardRepository.findByIdInAndProjectId(List.of(20L), 2L)).thenReturn(List.of(card));
        when(useCaseRepository.save(any(UseCase.class))).thenAnswer(inv -> inv.getArgument(0));

        UseCase updated = useCaseService.updateUseCase(1L, 2L, "Updated", "pre", "main",
                "alt", "post", List.of(10L), List.of(20L));

        assertThat(updated.getActors()).containsExactly(actor);
        assertThat(updated.getCrcCards()).containsExactly(card);
    }

    @Test
    void updateUseCase_throwsWhenActorIsOutsideProject() {
        when(useCaseRepository.findByIdAndProjectId(1L, 2L)).thenReturn(Optional.of(useCase));
        when(actorRepository.findByIdInAndProjectId(List.of(10L), 2L)).thenReturn(List.of());

        assertThatThrownBy(() -> useCaseService.updateUseCase(1L, 2L, "Updated", "pre", "main",
                "alt", "post", List.of(10L), List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("actors");
    }

    @Test
    void updateUseCase_throwsWhenCRCCardIsOutsideProject() {
        when(useCaseRepository.findByIdAndProjectId(1L, 2L)).thenReturn(Optional.of(useCase));
        when(crcCardRepository.findByIdInAndProjectId(List.of(20L), 2L)).thenReturn(List.of());

        assertThatThrownBy(() -> useCaseService.updateUseCase(1L, 2L, "Updated", "pre", "main",
                "alt", "post", List.of(), List.of(20L)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("CRC cards");
    }

    @Test
    void deleteUseCase_callsRepository() {
        when(useCaseRepository.findByIdAndProjectId(1L, 2L)).thenReturn(Optional.of(useCase));

        useCaseService.deleteUseCase(1L, 2L);

        verify(useCaseRepository).delete(useCase);
    }

    @Test
    void findUseCaseById_throwsWhenNotFound() {
        when(useCaseRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> useCaseService.findUseCaseById(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Use case not found");
    }
}
