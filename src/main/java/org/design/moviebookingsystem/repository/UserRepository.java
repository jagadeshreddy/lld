package org.design.moviebookingsystem.repository;

import org.design.moviebookingsystem.User;

import java.util.Optional;

public interface UserRepository {
    void save(User user);
    Optional<User> findById(String userId);
}
