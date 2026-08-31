package org.haroldpanto.system.service;

import org.haroldpanto.system.model.User;
import org.haroldpanto.system.repository.AuthenticationInterface;
import org.haroldpanto.system.repository.AuthenticationRepository;

public class AuthenticationService {

    private AuthenticationInterface authenticationRepo = new AuthenticationRepository();
    private UserService userService = new UserService();
    private User loggedUser;

    public AuthenticationStatus login(String email, String password) {
        User existingUser = userService.findUserByEmail(email);

        if (existingUser == null) {
            return AuthenticationStatus.NOT_EXIST_USER;
        }

        User authenticatedUser = authenticationRepo.login(email, password);
        if (authenticatedUser == null) {
            return AuthenticationStatus.NOT_EXIST_USER;
        }
        this.loggedUser = authenticatedUser;
        return AuthenticationStatus.LOGIN_SUCCES;
    }

    public User getLoggedUser() {
        return loggedUser;
    }

}
