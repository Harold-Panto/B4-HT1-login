package org.haroldpanto.system.utils;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneManager {

    private static SceneManager InstanciaSceneManager;
    private Stage stagePrincipal;

    private SceneManager() {

    }

    public static SceneManager getInstanciaSceneManager() {
        if (InstanciaSceneManager == null) {
            InstanciaSceneManager = new SceneManager();
        }
        return InstanciaSceneManager;
    }

    /**
     * Este metodo permite recibir un parametro de tipo Scene y es la escena que
     * e mostrara en el stage
     *
     * @param scene Escena a mostrar en el stage
     */
    public void changeScene(Scene scene) {
        try {
            stagePrincipal.setScene(scene);
            stagePrincipal.sizeToScene();
            stagePrincipal.show();
        } catch (NullPointerException objetoNulo) {
        }
    }

    public Stage getStagePrincipal() {
        return stagePrincipal;
    }

    public void setStagePrincipal(Stage stagePrincipal) {
        this.stagePrincipal = stagePrincipal;
    }

}
