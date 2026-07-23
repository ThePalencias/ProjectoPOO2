package org.kennethpalencia.controller;

import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import org.kennethpalencia.model.Circulo;
import org.kennethpalencia.model.Rectangulo;
import org.kennethpalencia.model.Superficie;
import org.kennethpalencia.model.Triangulo;
import org.kennethpalencia.view.SuperficieView;

public class SuperficieController {

    private SuperficieView vista;
    private List<Superficie> listaSuperficies = new ArrayList<>();
    private final double PRECIO_POR_M2 = 50.00; 

    public SuperficieController(SuperficieView vista) {
        this.vista = vista;
        iniciarEventos();
    }

    private void iniciarEventos() {

        vista.getCbTipoSuperficie().setOnAction(e -> cambiarFormulario());


        vista.getBtnGuardar().setOnAction(e -> guardarSuperficie());
        vista.getBtnCalcular().setOnAction(e -> calcularCotizacionTotal());
    }

    private void cambiarFormulario() {
        vista.getPanelCambiante().getChildren().clear();
        String seleccion = vista.getCbTipoSuperficie().getValue();

        if (seleccion == null) return;

        if (seleccion.equals("Círculo")) {
            vista.getTxtRadio().setPromptText("e.g. 3.5");
            vista.getPanelCambiante().getChildren().addAll(
                    new Label("Radio (metros):"), vista.getTxtRadio()
            );
        } else if (seleccion.equals("Rectángulo") || seleccion.equals("Triángulo")) {
            vista.getTxtBase().setPromptText("e.g. 4.0");
            vista.getTxtAltura().setPromptText("e.g. 5.0");
            vista.getPanelCambiante().getChildren().addAll(
                    new Label("Base (metros):"), vista.getTxtBase(),
                    new Label("Altura (metros):"), vista.getTxtAltura()
            );
        }
    }

    private void guardarSuperficie() {
        try {
            String id = vista.getTxtId().getText();
            String nombre = vista.getTxtNombre().getText();
            String tipo = vista.getCbTipoSuperficie().getValue();

            if (id.isEmpty() || nombre.isEmpty() || tipo == null) {
                mostrarAlerta("Campos vacíos", "Seleccione su forma y complete los espacios en blanco.");
                return;
            }

            Superficie nuevaSuperficie = null;

            if (tipo.equals("Círculo")) {
                double radio = Double.parseDouble(vista.getTxtRadio().getText());
                nuevaSuperficie = new Circulo(id, nombre, radio);
            } 
            else if (tipo.equals("Rectángulo")) 
            {
                double base = Double.parseDouble(vista.getTxtBase().getText());
                double altura = Double.parseDouble(vista.getTxtAltura().getText());
                nuevaSuperficie = new Rectangulo(id, nombre, base, altura);
            } 
            else if (tipo.equals("Triángulo")) 
            {
                double base = Double.parseDouble(vista.getTxtBase().getText());
                double altura = Double.parseDouble(vista.getTxtAltura().getText());
                nuevaSuperficie = new Triangulo(id, nombre, base, altura);
            }

            if (nuevaSuperficie != null) {
                listaSuperficies.add(nuevaSuperficie);
                double area = nuevaSuperficie.calcularArea();
                
                vista.getListResumen().getItems().add(
                        String.format("[%s] %s (%s) - Área: %.2f m²", 
                                id, nombre, tipo, area)
                );
                
                limpiarFormulario();
                mostrarAlerta("Éxito", "Superficie registrada correctamente.");
            }

        } catch (NumberFormatException ex) {
            mostrarAlerta("Error de Formato", "Ingrese números válidos en las medidas.");
        }
    }

    private void calcularCotizacionTotal() {
        double areaTotal = 0;
        for (Superficie sup : listaSuperficies) {
            areaTotal += sup.calcularArea();
        }

        double costoTotal = areaTotal * PRECIO_POR_M2;

        mostrarAlerta("Cotización Final", 
                String.format("Área Total Cubierta: %.2f m²\nCosto Total a Cubrir (Q.50.00/m²): Q.%.2f", 
                        areaTotal, costoTotal));
    }

    private void limpiarFormulario() {
        vista.getTxtId().clear();
        vista.getTxtNombre().clear();
        vista.getTxtBase().clear();
        vista.getTxtAltura().clear();
        vista.getTxtRadio().clear();
        vista.getCbTipoSuperficie().getSelectionModel().clearSelection();
        vista.getPanelCambiante().getChildren().clear();
    }

    private void mostrarAlerta(String titulo, String contenido) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(contenido);
        alert.showAndWait();
    }
}
