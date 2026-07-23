package org.kennethpalencia.system;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;
import org.kennethpalencia.controller.SuperficieController;
import org.kennethpalencia.view.SuperficieView;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        SuperficieView vista = new SuperficieView();
        
        // Conectamos el controlador con la vista
        new SuperficieController(vista);

        TabPane raiz = vista.getPanelPestana();
        Scene escena = new Scene(raiz, 450, 600);
        
        stage.setTitle("Constructora");
        stage.setScene(escena);
        stage.show();
    }
}