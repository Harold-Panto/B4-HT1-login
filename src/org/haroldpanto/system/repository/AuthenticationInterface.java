package org.haroldpanto.system.repository;

import org.haroldpanto.system.model.User;

public interface AuthenticationInterface {
    User login(String email, String password);
}
