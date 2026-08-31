package org.haroldpanto.system.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import org.haroldpanto.system.service.UserService;
import org.haroldpanto.system.service.UserStatus;
import org.haroldpanto.system.utils.AlertInformation;
import org.haroldpanto.system.utils.Validations;
import org.haroldpanto.system.utils.ViewFactory;

public class RegisterUserController implements Initializable {

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

    @FXML
    private TextField txtUser;
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtLastName;
    @FXML
    private TextField txtEmail;
    @FXML
    private PasswordField pwdPassword;
    @FXML
    private PasswordField pwdConfirmPassword;
    private Validations validate = new Validations();
    private AlertInformation alertInfo = new AlertInformation();
    private UserService userService = new UserService();

    @FXML
    public void onCancel(MouseEvent event) {
        ViewFactory viewFacto = new ViewFactory();
        viewFacto.viewLogin();
    }

    @FXML
    public void onCreateUser(MouseEvent event) {
        boolean isValidEmail = validate.validateEmail(txtEmail.getText().trim());
        if (isValidEmail == false) {
            alertInfo.viewAlert("ERROR", "ERROR EMAIL", "ERROR DE CAMPO", "HAS INGRESADO UN EMAIL INCORRECTO");
            return;
        }
        String user, name, lastName, email, password, confirmPassword;
        user = txtUser.getText().trim();
        name = txtName.getText().trim();
        lastName = txtLastName.getText().trim();
        email = txtEmail.getText().trim();
        password = pwdPassword.getText().trim();
        confirmPassword = pwdConfirmPassword.getText().trim();

        if (validate.emptyText(user) == true
                || validate.emptyText(name) == true
                || validate.emptyText(lastName) == true
                || validate.emptyText(email) == true
                || validate.emptyText(password) == true
                || validate.emptyText(confirmPassword) == true) {

            alertInfo.viewAlert("ERROR", "ERROR DE CAMPOS VACIOS", "ERROR DE CAMPO", "HAS DEJADP CAMPOS VACIOS EN EL FORMULARIO");
        }

        if (validate.validateLengthText(user, 25)
                || validate.validateLengthText(name, 50)
                || validate.validateLengthText(lastName, 50)
                || validate.validateLengthText(email, 25)
                || validate.validateLengthText(password, 35)) {

            //LONGITUD DE TEXTO
            String msfField = "";
            if (validate.validateLengthText(user, 25) == false) {
                msfField = "El campo USUARIO es mayor a 25 caracteres";
            }
            if (validate.validateLengthText(name, 50) == false) {
                msfField = "El campo NOMBRE es mayor a 50 caracteres";
            }
            if (validate.validateLengthText(lastName, 50) == false) {
                msfField = "El campo APELLIDO es mayor a 50 caracteres";
            }
            if (validate.validateLengthText(email, 25) == false) {
                msfField = "El campo MAIL es mayor a 25 caracteres";
            }
            if (validate.validateLengthText(password, 35) == false) {
                msfField = "El campo CONTRASEÑA es mayor a 35 caracteres";
            }
            if (msfField.isEmpty() == false) {
                alertInfo.viewAlert("ERROR", "ERROR DE CAMPOS", "ERROR CAMPO", msfField);
                return;
            }
            if (validate.equalsText(password, confirmPassword) == false) {
                alertInfo.viewAlert("ERROR", "ERROR DE CONTRASEÑA",
                        "ERROR", "SUS CONTRASEÑAS NO COINCIDEN");

                return;
            }
            UserStatus status
                    = userService.createUser(user, name, lastName, email, password);
            switch (status) {
                case UserStatus.ERROR_USER_CREATE ->
                    alertInfo.viewAlert("ERROR", "Error al crear usuario", "Fallo en el registro", "No se pudo crear el usuario. Intenta de nuevo.");
                case UserStatus.USER_CREATE -> {
                    alertInfo.viewAlert("INFO", "Registro exitoso", "Usuario creado", "Tu cuenta fue creada correctamente");
                    new ViewFactory().viewLogin();
                }
                case UserStatus.FIELDS_EMPTY ->
                    alertInfo.viewAlert("ERROR", "Campos vacíos", "Faltan datos", "Debes completar todos los campos del formulario");
                case UserStatus.VALUE_LENGHT_INVALID ->
                    alertInfo.viewAlert("ERROR", "Longitud inválida", "Campo demasiado largo", "Uno de los campos supera el límite de caracteres permitido");
                default ->
                    alertInfo.viewAlert("ERROR", "Error desconocido", "Algo salió mal", "Ocurrió un error inesperado al registrar el usuario");
            }

        }
    }
}
