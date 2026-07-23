package org.kennethpalencia.view;

import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;

public class EmpleadoView {
    
    private TabPane panelPestaña = new TabPane();
    
    public EmpleadoView(){
        iniciarvista();
    }
    
    private void iniciarvista(){
        Tab tabRegistro = new Tab("Registro");
        Tab tabResumen = new Tab("Lista Resumen");
        
        panelPestaña.getTabs().addAll(tabRegistro, tabResumen);
    }

    public TabPane getPanelPestaña() {
        return panelPestaña;
    }

    public void setPanelPestaña(TabPane panelPestaña) {
        this.panelPestaña = panelPestaña;
    }
    
    
    
}
