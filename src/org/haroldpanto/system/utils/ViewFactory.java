package org.haroldpanto.system.utils;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URL;
import javafx.fxml.FXMLLoader;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import org.haroldpanto.system.ClasePrincipal;

public class ViewFactory {

    private final String PHAT_VIEWS = "/org/haroldpanto/system/view/";

    public Scene loadFileFXML(String nameFXML, int whidth, int heigth) {
        String pathOffile = PHAT_VIEWS + nameFXML;
        try {
            //FXMLLoader
            FXMLLoader loaderFXML = new FXMLLoader();
            //Leer la URL del archivo
            //Llamar al archivo main
            URL urlFile = ClasePrincipal.class.getResource(pathOffile);
            loaderFXML.setBuilderFactory(new JavaFXBuilderFactory());
            loaderFXML.setLocation(urlFile);

            return new Scene(loaderFXML.load(), whidth, heigth);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public void loadScene(String nameFXML) {
        Scene scene = null;

        try {
            switch (nameFXML) {
                case "login" -> {
                    SceneManager.getInstanciaSceneManager().getStagePrincipal().setTitle("LOGIN DE USUARIOS");
                    SceneManager.getInstanciaSceneManager().getStagePrincipal().setResizable(false);
                    SceneManager.getInstanciaSceneManager().getStagePrincipal().getIcons().add(new Image(ClasePrincipal.class.getResourceAsStream("/org/haroldpanto/system/utils/Image/pibble2.png")));
                    scene = loadFileFXML("viewLogin.fxml", 450, 600);
                }
                case "register" -> {
                    SceneManager.getInstanciaSceneManager().getStagePrincipal().setTitle("REGISTRO USUARIO");
                    SceneManager.getInstanciaSceneManager().getStagePrincipal().setResizable(false);
                    scene = loadFileFXML("RegisterView.fxml", 450, 600);
                }
                case "mainMenu" -> {
                    SceneManager.getInstanciaSceneManager().getStagePrincipal().setTitle("MENU PRINCIPAL");
                    SceneManager.getInstanciaSceneManager().getStagePrincipal().setResizable(true);
                    scene = loadFileFXML("MainMenuView.fxml", 600, 400);
                }
                default ->
                    scene = loadFileFXML("viewLogin.fxml", 450, 600);
            }

            SceneManager.getInstanciaSceneManager().changeScene(scene);
        } catch (NullPointerException objetoNulo) {
            System.out.println("error load scene");
        }

    }

    public void viewLogin() {
        loadScene("login");
    }

    public void viewRegister() {
        loadScene("register");
    }
    
    public void viewMainMenu(){
        loadScene("mainMenu");
    }

}
