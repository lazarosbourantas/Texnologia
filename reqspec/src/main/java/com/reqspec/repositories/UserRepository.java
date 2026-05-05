package com.reqspec.repositories;

import com.reqspec.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository gia users.
 * Edw einai ta queries pou xreiazontai sto login/register.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Psaxnei xrhsth me username.
     *
     * @param username to username pou psaxnoume
     * @return Optional me user an vrethei
     */
    // Optional giati sto login mporei na mhn uparxei o xrhsths.
    Optional<User> findByUsername(String username);

    /**
     * Elegxei an to username einai hdh piasmeno.
     *
     * @param username username gia elegxo
     * @return true an uparxei hdh
     */
    // Xrhsimo sto register prin ginei save.
    boolean existsByUsername(String username);

    /**
     * Elegxei an to email einai hdh sth vash.
     *
     * @param email email gia elegxo
     * @return true an uparxei hdh
     */
    // Kai to email prepei na meinei monadiko.
    boolean existsByEmail(String email);
}
