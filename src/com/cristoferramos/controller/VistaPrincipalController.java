/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.controller;
import com.cristoferramos.view.RegistroView;
import com.cristoferramos.view.ResumenView;
import com.cristoferramos.view.VistaPrincipalView;

/**
 *
 * @author Cristofer Ramos
 */
public class VistaPrincipalController{
    private final VistaPrincipalView vistaPrincipalView;
    
    public VistaPrincipalController(VistaPrincipalView vistaPrincipalView){
        this.vistaPrincipalView = vistaPrincipalView;
        construirControladores();
        construirAcciones();
    }

    private void construirControladores(){
        new RegistroController(
                RegistroView.getInstanciaRegistroView()
        );
        new ResumenController(
                ResumenView.getInstanciaResumenView()
        );
    }
    
    private void construirAcciones(){
        vistaPrincipalView.getTabRegistro().setContent(
                RegistroView
                        .getInstanciaRegistroView()
                        .getInstanciaPanel()
        );
        vistaPrincipalView.getTabResumen().setContent(
                ResumenView
                        .getInstanciaResumenView()
                        .getInstanciaPanel()
        );
    }
}
