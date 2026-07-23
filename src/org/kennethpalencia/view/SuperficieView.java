package org.kennethpalencia.view;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class SuperficieView {

    private TabPane panelPestana = new TabPane();

    private TextField txtId = new TextField();
    private TextField txtNombre = new TextField();
    private ComboBox<String> cbTipoSuperficie = new ComboBox<>();
    
    
    private VBox panelCambiante = new VBox(12);
    private TextField txtBase = new TextField();
    private TextField txtAltura = new TextField();
    private TextField txtRadio = new TextField();

    private Button btnGuardar = new Button("Agregar Superficie");
    private Button btnCalcular = new Button("Calcular Cotización Total");
    private ListView<String> listResumen = new ListView<>();

    public SuperficieView() {
        iniciarVista();
    }

    private void iniciarVista() {
        Tab tabRegistro = new Tab("Registro de Área");
        tabRegistro.setClosable(false);

        StackPane stackRegistro = new StackPane();
        stackRegistro.setPadding(new Insets(20));

        VBox tarjetaRegistro = new VBox(12);

        txtId.setPromptText("e.g. SUP-001");
        txtNombre.setPromptText("e.g. Sala Principal");

        cbTipoSuperficie.getItems().addAll("Círculo", "Rectángulo", "Triángulo");
        cbTipoSuperficie.setPromptText("Seleccione tipo de forma: ");
        cbTipoSuperficie.setMaxWidth(Double.MAX_VALUE);

        btnGuardar.setMaxWidth(Double.MAX_VALUE);

        tarjetaRegistro.getChildren().addAll(
                new Label("ID de la Superficie:"), txtId,
                new Label("Nombre/Ubicación:"), txtNombre,
                new Label("Forma de la Superficie:"), cbTipoSuperficie,
                panelCambiante, 
                btnGuardar);

        stackRegistro.getChildren().add(tarjetaRegistro);
        tabRegistro.setContent(stackRegistro);

        Tab tabResumen = new Tab("Resumen y Cotización");
        tabResumen.setClosable(false);
        StackPane stackResumen = new StackPane();
        stackResumen.setPadding(new Insets(20));
        VBox cardResumen = new VBox(15);

        btnCalcular.setMaxWidth(Double.MAX_VALUE);
        cardResumen.getChildren().addAll(new Label("Listado de Áreas Registradas"), listResumen, btnCalcular);

        stackResumen.getChildren().add(cardResumen);
        tabResumen.setContent(stackResumen);

        panelPestana.getTabs().addAll(tabRegistro, tabResumen);
    }


    public TabPane getPanelPestana() { 
        return panelPestana;
    }
    public TextField getTxtId() { 
        return txtId; 
    }
    public TextField getTxtNombre() { 
        return txtNombre; 
    }
    public ComboBox<String> getCbTipoSuperficie() { 
        return cbTipoSuperficie; 
    }
    public VBox getPanelCambiante() { 
        return panelCambiante; 
    }
    public TextField getTxtBase() { 
        return txtBase; 
    }
    public TextField getTxtAltura() { 
        return txtAltura; 
    }
    public TextField getTxtRadio() { 
        return txtRadio; 
    }
    public Button getBtnGuardar() { 
        return btnGuardar; 
    }
    public Button getBtnCalcular() { 
        return btnCalcular; 
    }
    public ListView<String> getListResumen() { 
        return listResumen; 
    }
}