package org.design.moviebookingsystem.service;

import org.design.moviebookingsystem.User;

import java.util.Optional;

public interface UserService {
    User createUser(String name, String email, String phoneNumber);
    Optional<User> getUserById(String userId);
    Optional<User> getUserByEmailId(String emailId);

}
