package com.reqspec.services;

import com.reqspec.domain.User;
import com.reqspec.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests gia UserService me mocked repository kai encoder.
 */
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    private User existingUser;

    @BeforeEach
    void setUp() {
        // Uparxon user gia login/profile tests.
        existingUser = new User("jdoe", "$2a$encoded", "jdoe@test.com", "John Doe");
    }

    @Test
    void registerUser_savesNewUserWithEncodedPassword() {
        // Kanena duplicate, ara to register prepei na proxwrhsei.
        when(userRepository.existsByUsername("newuser")).thenReturn(false);
        when(userRepository.existsByEmail("new@test.com")).thenReturn(false);
        // O encoder einai mock gia na elegxoume oti swzetai encoded timh.
        when(passwordEncoder.encode("rawpass")).thenReturn("$2a$encoded");
        when(userRepository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        User saved = userService.registerUser("newuser", "rawpass", "new@test.com", "New User");

        assertThat(saved.getUsername()).isEqualTo("newuser");
        assertThat(saved.getPassword()).isEqualTo("$2a$encoded");
        verify(userRepository).save(any(User.class));
    }

    @Test
    void registerUser_throwsWhenUsernameAlreadyTaken() {
        // An to username uparxei, den prepei na koitaksei kan save.
        when(userRepository.existsByUsername("jdoe")).thenReturn(true);

        assertThatThrownBy(() -> userService.registerUser("jdoe", "pass", "x@test.com", "Name"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Username already taken");
    }

    @Test
    void registerUser_throwsWhenEmailAlreadyRegistered() {
        when(userRepository.existsByUsername("other")).thenReturn(false);
        when(userRepository.existsByEmail("jdoe@test.com")).thenReturn(true);

        assertThatThrownBy(() -> userService.registerUser("other", "pass", "jdoe@test.com", "Name"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Email already registered");
    }

    @Test
    void loadUserByUsername_returnsUserWhenFound() {
        when(userRepository.findByUsername("jdoe")).thenReturn(Optional.of(existingUser));

        var details = userService.loadUserByUsername("jdoe");

        assertThat(details.getUsername()).isEqualTo("jdoe");
    }

    @Test
    void loadUserByUsername_throwsWhenNotFound() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.loadUserByUsername("ghost"))
                .isInstanceOf(UsernameNotFoundException.class);
    }

    @Test
    void updateProfile_updatesEmailAndFullName() {
        when(userRepository.findByUsername("jdoe")).thenReturn(Optional.of(existingUser));
        when(userRepository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        User updated = userService.updateProfile("jdoe", "newemail@test.com", "John Updated", null);

        assertThat(updated.getEmail()).isEqualTo("newemail@test.com");
        assertThat(updated.getFullName()).isEqualTo("John Updated");
    }

    @Test
    void updateProfile_updatesPasswordWhenProvided() {
        // Me neo password perimenoume na mpei encoded timh.
        when(userRepository.findByUsername("jdoe")).thenReturn(Optional.of(existingUser));
        when(passwordEncoder.encode("newpass")).thenReturn("$2a$newencoded");
        when(userRepository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        User updated = userService.updateProfile("jdoe", "jdoe@test.com", "John Doe", "newpass");

        assertThat(updated.getPassword()).isEqualTo("$2a$newencoded");
    }
}
