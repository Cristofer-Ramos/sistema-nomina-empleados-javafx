/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.cristoferramos.system;
import com.cristoferramos.controller.SceneManagerController;
import javafx.application.Application;
import javafx.stage.Stage;
/**
 *
 * @author Cristofer Ramos
 */
public class Principal extends Application{
    
    public static void main(String[] args){
         launch(args);
    }
    
    @Override
    public void start(Stage escenarioPrincipal){
        escenarioPrincipal.setTitle("Sistema Nómina Empleados");
        SceneManagerController
                .getInstanciaSceneManagerController()
                .setEscenarioPrincipal(escenarioPrincipal);
        SceneManagerController
                .getInstanciaSceneManagerController()
                .vistaPrincipal();
        
    }
}
