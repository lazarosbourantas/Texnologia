package com.reqspec.controllers;

import com.reqspec.config.SecurityConfig;
import com.reqspec.domain.Project;
import com.reqspec.domain.User;
import com.reqspec.services.ProjectsService;
import com.reqspec.services.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

/**
 * Tests gia to ProjectsController me fake logged in xrhsth.
 */
@WebMvcTest(value = ProjectsController.class,
        excludeAutoConfiguration = UserDetailsServiceAutoConfiguration.class)
@Import(SecurityConfig.class)
@ActiveProfiles("test")
class ProjectsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProjectsService projectsService;

    @MockBean
    private UserService userService;

    private User user;
    private Project project;

    @BeforeEach
    void setUp() {
        // Koino test data gia na mhn to ftiaxnoume se kathe test.
        user = new User("alice", "$2a$pass", "alice@test.com", "Alice");
        project = new Project("Alpha", "First project");
        project.setOwner(user);
    }

    @Test
    @WithMockUser(username = "alice")
    void getProjects_returnsListView() throws Exception {
        // Mockaroume ton logged in xrhsth kai ta projects pou anhkoun se auton.
        when(userService.findByUsername("alice")).thenReturn(user);
        when(projectsService.findProjectsByOwner(any())).thenReturn(List.of(project));

        mockMvc.perform(get("/projects"))
                .andExpect(status().isOk())
                .andExpect(view().name("projects/list"))
                .andExpect(model().attributeExists("projects"));
    }

    @Test
    @WithMockUser(username = "alice")
    void getNewProjectForm_returnsCreateView() throws Exception {
        mockMvc.perform(get("/projects/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("projects/create"));
    }

    @Test
    @WithMockUser(username = "alice")
    void postCreateProject_redirectsToList() throws Exception {
        // To service epistrefei to project opws tha gurnouse meta to save.
        when(userService.findByUsername("alice")).thenReturn(user);
        when(projectsService.createProject(anyString(), anyString(), any(User.class)))
                .thenReturn(project);

        // To post thelei csrf kai meta prepei na gyrisei sth lista.
        mockMvc.perform(post("/projects")
                        .with(csrf())
                        .param("name", "Alpha")
                        .param("description", "First project"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/projects"));
    }

    @Test
    @WithMockUser(username = "alice")
    void postDeleteProject_redirectsToListAfterDeletion() throws Exception {
        // H diagrafh epitrepetai mono an o xrhsths einai owner.
        when(projectsService.isOwner(eq(1L), eq("alice"))).thenReturn(true);

        mockMvc.perform(post("/projects/1/delete").with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/projects"));

        // Telika prepei na klhthei h diagrafh sto service.
        verify(projectsService).deleteProject(1L);
    }
}
