package com.reqspec.repositories;

import com.reqspec.domain.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration tests for {@link UserRepository} using an in-memory H2 database.
 */
@DataJpaTest
@ActiveProfiles("test")
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = new User("jdoe", "encoded_pass", "jdoe@example.com", "John Doe");
        userRepository.save(testUser);
    }

    @Test
    void findByUsername_returnsUserWhenExists() {
        Optional<User> found = userRepository.findByUsername("jdoe");
        assertThat(found).isPresent();
        assertThat(found.get().getEmail()).isEqualTo("jdoe@example.com");
    }

    @Test
    void findByUsername_returnsEmptyWhenNotExists() {
        Optional<User> found = userRepository.findByUsername("unknown");
        assertThat(found).isEmpty();
    }

    @Test
    void existsByUsername_returnsTrueWhenExists() {
        assertThat(userRepository.existsByUsername("jdoe")).isTrue();
    }

    @Test
    void existsByUsername_returnsFalseWhenNotExists() {
        assertThat(userRepository.existsByUsername("nobody")).isFalse();
    }

    @Test
    void existsByEmail_returnsTrueWhenExists() {
        assertThat(userRepository.existsByEmail("jdoe@example.com")).isTrue();
    }

    @Test
    void existsByEmail_returnsFalseWhenNotExists() {
        assertThat(userRepository.existsByEmail("other@example.com")).isFalse();
    }
}
