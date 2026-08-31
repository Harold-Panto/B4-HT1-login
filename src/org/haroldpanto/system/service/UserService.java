package org.haroldpanto.system.service;

import org.haroldpanto.system.model.User;
import org.haroldpanto.system.repository.UserRepository;
import org.haroldpanto.system.utils.AlertInformation;
import org.haroldpanto.system.utils.Validations;

public class UserService {

    private Validations validate = new Validations();
    private AlertInformation alertInfo = new AlertInformation();
    private UserRepository userRepo = new UserRepository();

    public UserStatus createUser(String user, String name, String lastName,
            String email, String password) {
        if (validate.emptyText(user) == true
                || validate.emptyText(name) == true
                || validate.emptyText(lastName) == true
                || validate.emptyText(email) == true
                || validate.emptyText(password) == true) {

            alertInfo.viewAlert("ERROR", "ERROR DE CAMPOS VACIOS",
                    "ERROR DE CAMPO",
                    "DEJÓ CAMPOS VACIOS DEL FORMULARIO");
            return UserStatus.FIELDS_EMPTY;
        }
        try {
            User newUser = new User(password, email, name, lastName, user);
            userRepo.create(newUser);
            return UserStatus.USER_CREATE;
        } catch (Exception e) {
            return UserStatus.ERROR_USER_CREATE;
        }
    }

    public User findUserByEmail(String email) {
        return userRepo.findByEmail(email);
    }
}
