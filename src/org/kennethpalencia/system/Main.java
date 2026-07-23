package org.kennethpalencia.system;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TabPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import org.kennethpalencia.model.Empleado;
import org.kennethpalencia.view.EmpleadoView;

/**
 *
 * @author aruba
 */
public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        EmpleadoView vista = new EmpleadoView();

        TabPane raiz = vista.getPanelPestaña();
        Scene escena = new Scene(raiz, 450, 600);
        stage.setScene(escena);
        stage.show();
        
         // Empleado emp = new Empleado();
         // emp.id = "12";
    }

}