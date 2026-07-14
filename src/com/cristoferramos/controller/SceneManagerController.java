/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.controller;
import com.cristoferramos.view.VistaPrincipalView;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javax.swing.JOptionPane;

/**
 *
 * @author Cristofer Ramos
 */
public class SceneManagerController{
    private static SceneManagerController instanciaSceneManagerController;
    private Stage escenarioPrincipal;
    public SceneManagerController(){
    }

    public SceneManagerController(Stage escenarioPrincipal){
        this.escenarioPrincipal = escenarioPrincipal;
    }

    public static SceneManagerController getInstanciaSceneManagerController(){
        if (instanciaSceneManagerController == null){
            instanciaSceneManagerController = new SceneManagerController();
        }
        return instanciaSceneManagerController;
    }

    public void setEscenarioPrincipal(Stage escenarioPrincipal){
        this.escenarioPrincipal = escenarioPrincipal;
    }

    public Stage getEscenarioPrincipal(){
        return escenarioPrincipal;
    }

    public void cambiarEscena(Pane panelView, int ancho, int alto){
        try {
            Scene escenaPrincipal = new Scene(panelView, ancho, alto);
             escenaPrincipal.getStylesheets().add(
                getClass().getResource("/com/cristoferramos/styles/VistaPrincipalStyle.css")
                .toExternalForm()
        );

        escenaPrincipal.getStylesheets().add(
                getClass().getResource("/com/cristoferramos/styles/RegistroStyle.css")
                .toExternalForm()
        );

        escenaPrincipal.getStylesheets().add(
                getClass().getResource("/com/cristoferramos/styles/ResumenStyle.css")
                .toExternalForm()
        );
            escenarioPrincipal.setScene(escenaPrincipal);
            escenarioPrincipal.sizeToScene();
            escenarioPrincipal.show();
        }catch (NullPointerException objetoNulo){
            JOptionPane.showMessageDialog(
                    null,
                    "Error: El escenario principal no ha sido inicializado."
            );
        }
    }

    public void vistaPrincipal(){
        try {
            VistaPrincipalView vistaPrincipal = VistaPrincipalView.getInstanciaVistaPrincipalView();
            cambiarEscena(
                    vistaPrincipal.getInstanciaPanel(),900,650);
            new VistaPrincipalController(vistaPrincipal);
        }catch (Exception e){
            JOptionPane.showMessageDialog(
                    null, 
                    "Error al cargar la vista principal."
            );
        }
    }
}