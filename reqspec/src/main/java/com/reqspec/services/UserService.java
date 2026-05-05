package com.reqspec.services;

import com.reqspec.domain.User;
import com.reqspec.repositories.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Edw einai h logikh gia tous xrhstes.
 * To xrhsimopoiei kai to Spring Security gia login.
 */
@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Fortwnei xrhsth me username gia to login.
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // To Spring Security perimenei error an den vrethei o xrhsths.
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }

    /**
     * Kanei register neo xrhsth me encoded password.
     *
     * @throws IllegalArgumentException an uparxei hdh username h email
     */
    @Transactional
    public User registerUser(String username, String rawPassword, String email, String fullName) {
        // Prwta koitame to username gia na mhn ftiaxtoun diploi logariasmoi.
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username already taken: " + username);
        }
        // Kai to email prepei na einai monadiko.
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already registered: " + email);
        }
        // Den swzoume pote to raw password opws hrthe apo th forma.
        User user = new User(username, passwordEncoder.encode(rawPassword), email, fullName);
        // Edw apo8hkeuetai o kainourios xrhsths.
        return userRepository.save(user);
    }

    /**
     * Allazei ta stoixeia tou trexonta xrhsth.
     * To password allazei mono an dwthei kati.
     */
    @Transactional
    public User updateProfile(String currentUsername, String newEmail,
                               String newFullName, String newRawPassword) {
        // Vriskoume ton trexonta xrhsth apo to username tou session.
        User user = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + currentUsername));
        // Email kai onoma allazoun kathe fora apo th forma.
        user.setEmail(newEmail);
        user.setFullName(newFullName);
        // An afhsei keno password, krataei to palio.
        if (newRawPassword != null && !newRawPassword.isBlank()) {
            user.setPassword(passwordEncoder.encode(newRawPassword));
        }
        // Swzoume ton idio xrhsth me ta nea stoixeia.
        return userRepository.save(user);
    }

    /**
     * Psaxnei xrhsth me username.
     */
    public User findByUsername(String username) {
        // Xrhsimo otan alloi controllers theloun olo to User object.
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }
}
