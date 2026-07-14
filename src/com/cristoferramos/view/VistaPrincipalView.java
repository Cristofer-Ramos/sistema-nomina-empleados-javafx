/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.view;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

/**
 *
 * @author Cristofer Ramso
 */
public class VistaPrincipalView{
    private static VistaPrincipalView instanciaVistaPrincipalView;
    private Pane instanciaPanel;
    private TabPane seccionTabs;
    private Tab tabRegistro;
    private Tab tabResumen;
    private VBox cajaVertical;
    
    private VistaPrincipalView(){
        construirVista();
    }

    private void construirVista(){
        
        instanciaPanel = new Pane();
        instanciaPanel.setPrefSize(900,650);

        cajaVertical = new VBox();
        cajaVertical.setPrefSize(900,650);

        seccionTabs = new TabPane();
        seccionTabs.setPrefSize(900,650);

        tabRegistro = new Tab("Registro");
        tabRegistro.setClosable(false);

        tabResumen = new Tab("Resumen");
        tabResumen.setClosable(false);

        seccionTabs.getTabs().addAll(
                tabRegistro,
                tabResumen
        );

        cajaVertical.getChildren().add(seccionTabs);
        instanciaPanel.getChildren().add(cajaVertical);

    }

    public static VistaPrincipalView getInstanciaVistaPrincipalView(){
        if (instanciaVistaPrincipalView == null){
            instanciaVistaPrincipalView = new VistaPrincipalView();
        }
        return instanciaVistaPrincipalView;
    }

    public Pane getInstanciaPanel(){
        return instanciaPanel;
    }

    public void setInstanciaPanel(Pane instanciaPanel){
        this.instanciaPanel = instanciaPanel;
    }

    public TabPane getSeccionTabs(){
        return seccionTabs;
    }

    public void setSeccionTabs(TabPane seccionTabs){
        this.seccionTabs = seccionTabs;
    }

    public Tab getTabRegistro(){
        return tabRegistro;
    }

    public void setTabRegistro(Tab tabRegistro){
        this.tabRegistro = tabRegistro;
    }

    public Tab getTabResumen() {
        return tabResumen;
    }

    public void setTabResumen(Tab tabResumen){
        this.tabResumen = tabResumen;
    }

    public VBox getCajaVertical(){
        return cajaVertical;
    }

    public void setCajaVertical(VBox cajaVertical){
        this.cajaVertical = cajaVertical;
    }
}
