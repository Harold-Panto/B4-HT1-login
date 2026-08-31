package org.haroldpanto.system.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import org.haroldpanto.system.service.AuthenticationService;
import org.haroldpanto.system.service.AuthenticationStatus;
import org.haroldpanto.system.utils.AlertInformation;
import org.haroldpanto.system.utils.ViewFactory;

public class LoginController implements Initializable {

    @FXML
    private TextField txtUser;
    @FXML
    private PasswordField pwdPassword;

    private AlertInformation alertInfo = new AlertInformation();
    private AuthenticationService authenticationService = new AuthenticationService();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    @FXML
    public void onRegister(MouseEvent event) {
        ViewFactory viewFacto = new ViewFactory();
        viewFacto.viewRegister();
    }

    @FXML
    public void onLogin(Event event) {
        String email = txtUser.getText().trim();
        String password = pwdPassword.getText().trim();
        AuthenticationStatus status = authenticationService.login(email, password);
        switch (status) {
            case AuthenticationStatus.LOGIN_SUCCES -> {
                ViewFactory viewFacto = new ViewFactory();
                viewFacto.viewMainMenu();
            }
            case AuthenticationStatus.NOT_EXIST_USER -> {
                 alertInfo.viewAlert("ERROR", "Credenciales incorrectas", "No se pudo iniciar sesión",
                "No existe una cuenta con este correo  o la contraseña es incorrecta. intentelo de nuevo o registrese");
            }
        }
       
    }
}

