package org.haroldpanto.system.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import org.haroldpanto.system.utils.ViewFactory;

public class MainMenuController implements Initializable {

    @FXML
    private Label lblBienvenido;
    @FXML
    private Button btnMain;
    @FXML
    private Button btnProfile;
    @FXML
    private Button btnConfig;
    @FXML
    private Button btnCerrarSesion;
    private ViewFactory viewFactory;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.viewFactory = new ViewFactory();
    }

    @FXML
    public void onMain(ActionEvent event) {
    }
    @FXML
    public void onProfile(ActionEvent event) {
    }
    @FXML
    public void onConfig(ActionEvent event) {
    }
    @FXML
    public void onCerrarSesion(ActionEvent event) {
        viewFactory.viewLogin();
    }
}
