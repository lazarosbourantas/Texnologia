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
 * Repository tests gia users me H2 vash.
 * Koitame ta custom find/exists queries.
 */
@DataJpaTest
@ActiveProfiles("test")
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    private User testUser;

    @BeforeEach
    void setUp() {
        // Enas xrhsths sth vash gia ola ta query tests.
        testUser = new User("jdoe", "encoded_pass", "jdoe@example.com", "John Doe");
        userRepository.save(testUser);
    }

    @Test
    void findByUsername_returnsUserWhenExists() {
        // Uparxon username prepei na gurnaei Optional me user.
        Optional<User> found = userRepository.findByUsername("jdoe");
        assertThat(found).isPresent();
        assertThat(found.get().getEmail()).isEqualTo("jdoe@example.com");
    }

    @Test
    void findByUsername_returnsEmptyWhenNotExists() {
        // Agnwsto username prepei na meinei empty Optional.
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
        // Elegxoume kai arnhtiko case gia email pou den swthike.
        assertThat(userRepository.existsByEmail("other@example.com")).isFalse();
    }
}
