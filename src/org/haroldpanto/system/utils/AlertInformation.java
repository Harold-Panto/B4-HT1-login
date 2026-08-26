package org.haroldpanto.system.utils;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class AlertInformation {

  
    public AlertInformation() {
    }

    /**
     * Muestra una ventana de alerta de JavaFX.
     *
     * @param tipo       Indica el tipo de alerta (Ej: "INFO", "WARNING", "ERROR", "CONFIRMATION", "NONE").
     * @param titulo     El título de la ventana de la alerta.
     * @param encabezado El texto del encabezado de la alerta.
     * @param mensaje    El mensaje principal o contenido de la alerta.
     */
    public void viewAlert(String tipo, String titulo, String encabezado, String mensaje) {
        
        // Variable local para almacenar el tipo de alerta de JavaFX
        AlertType alertType;

        // Switch para mapear el String recibido al AlertType correspondiente
        alertType = switch (tipo.toUpperCase()) {
            case "INFO", "INFORMATION" -> AlertType.INFORMATION;
            case "WARNING" -> AlertType.WARNING;
            case "ERROR" -> AlertType.ERROR;
            case "CONFIRMATION" -> AlertType.CONFIRMATION;
            case "NONE" -> AlertType.NONE;
            default -> AlertType.INFORMATION;
        }; // Si el tipo no es reconocido, se asigna INFORMATION por defecto

        // Instanciar la alerta con el tipo determinado
        Alert alert = new Alert(alertType);
        
        // Configurar las propiedades de la alerta
        alert.setTitle(titulo);
        alert.setHeaderText(encabezado);
        alert.setContentText(mensaje);

        // Mostrar la alerta y esperar a que el usuario interactúe con ella
        alert.showAndWait();
    }
}