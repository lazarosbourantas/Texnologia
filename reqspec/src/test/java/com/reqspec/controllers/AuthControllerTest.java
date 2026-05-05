package com.reqspec.controllers;

import com.reqspec.config.SecurityConfig;
import com.reqspec.services.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

/**
 * Tests gia to AuthController me MockMvc.
 * Edw koitame login/register xwris na trexei olo to app.
 */
@WebMvcTest(value = AuthController.class,
        excludeAutoConfiguration = UserDetailsServiceAutoConfiguration.class)
@Import(SecurityConfig.class)
@ActiveProfiles("test")
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Test
    void getLogin_returnsLoginView() throws Exception {
        // Aplo get sto login prepei na deixnei th swsth selida.
        mockMvc.perform(get("/login"))
                .andExpect(status().isOk())
                .andExpect(view().name("auth/login"));
    }

    @Test
    void getRegister_returnsRegisterView() throws Exception {
        mockMvc.perform(get("/register"))
                .andExpect(status().isOk())
                .andExpect(view().name("auth/register"));
    }

    @Test
    void postRegister_redirectsToLoginOnSuccess() throws Exception {
        // Vazoume csrf giati to Spring Security to zhtaei sta post.
        mockMvc.perform(post("/register")
                        .with(csrf())
                        .param("username", "newuser")
                        .param("password", "password123")
                        .param("email", "newuser@test.com")
                        .param("fullName", "New User"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));

        // Elegxoume oti o controller perase swsta ta form values sto service.
        verify(userService).registerUser("newuser", "password123", "newuser@test.com", "New User");
    }

    @Test
    void postRegister_redirectsBackToRegisterOnError() throws Exception {
        // Kanoume mock to service na apotuxei san na uparxei hdh username.
        doThrow(new IllegalArgumentException("Username already taken"))
                .when(userService).registerUser(anyString(), anyString(), anyString(), anyString());

        // Se error den menei sthn idia request, kanei redirect pisw sto register.
        mockMvc.perform(post("/register")
                        .with(csrf())
                        .param("username", "taken")
                        .param("password", "pass")
                        .param("email", "taken@test.com")
                        .param("fullName", "Taken User"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/register"));
    }
}
