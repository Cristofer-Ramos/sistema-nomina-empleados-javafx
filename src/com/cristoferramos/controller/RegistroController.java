/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.controller;
import com.cristoferramos.modelo.AppDate;
import com.cristoferramos.modelo.Asalariado;
import com.cristoferramos.modelo.Comisionista;
import com.cristoferramos.modelo.Empleado;
import com.cristoferramos.modelo.PorHoras;
import com.cristoferramos.view.RegistroView;
import com.cristoferramos.view.ResumenView;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javax.swing.JOptionPane;

/**
 *
 * @author Cristofer Ramso
 */
public class RegistroController{
    
    private final RegistroView registroView;

    public RegistroController(RegistroView registroView){
        this.registroView = registroView;
        construirControladores();
        construirAcciones();
    }

    private void construirControladores(){
        registroView.getCmbTipoEmpleado()
                .getItems()
                .addAll(
                        "Asalariado",
                        "Por Horas",
                        "Comisionista"
                );
        ocultarCampos();
    }

    private void construirAcciones(){
        registroView.getCmbTipoEmpleado()
                .setOnAction(e -> cambiarFormulario());
        registroView.getBtnGuardar()
                .setOnAction(e -> guardarEmpleado());
        registroView.getBtnLimpiar()
                .setOnAction(e -> limpiarFormulario());
    }

    private void cambiarFormulario(){
        ocultarCampos();
        String tipo =
                registroView
                .getCmbTipoEmpleado()
                .getValue();
        if(tipo == null){
            return;
        }
        switch(tipo){
            case "Asalariado":
                mostrarAsalariado();
                break;
            case "Por Horas":
                mostrarPorHoras();
                break;
            case "Comisionista":
                mostrarComisionista();
                break;
        }
    }

    private void ocultarCampos(){
        registroView.getLblSueldoMensual()
                .setVisible(false);
        registroView.getTxtSueldoMensual()
                .setVisible(false);
        registroView.getLblCostoHora()
                .setVisible(false);
        registroView.getTxtCostoHora()
                .setVisible(false);
        registroView.getLblHorasTrabajadas()
                .setVisible(false);
        registroView.getTxtHorasTrabajadas()
                .setVisible(false);
        registroView.getLblVentasTotales()
                .setVisible(false);
        registroView.getTxtVentasTotales()
                .setVisible(false);
        registroView.getLblPorcentajeComision()
                .setVisible(false);
        registroView.getTxtPorcentajeComision()
                .setVisible(false);
    }
    
    private void cambiarVisibilidadCampo(Label lbl, TextField txt, boolean visible) {
    lbl.setVisible(visible);
    lbl.setManaged(visible);
    txt.setVisible(visible);
    txt.setManaged(visible);
    }

    private void mostrarAsalariado(){
        registroView.getLblSueldoMensual()
                .setVisible(true);
        registroView.getTxtSueldoMensual()
                .setVisible(true); 
    }

    private void mostrarPorHoras(){
        registroView.getLblCostoHora()
                .setVisible(true);
        registroView.getTxtCostoHora()
                .setVisible(true);
        registroView.getLblHorasTrabajadas()
                .setVisible(true);
        registroView.getTxtHorasTrabajadas()
                .setVisible(true);
    }

    private void mostrarComisionista(){
        registroView.getLblVentasTotales()
                .setVisible(true);
        registroView.getTxtVentasTotales()
                .setVisible(true);
        registroView.getLblPorcentajeComision()
                .setVisible(true);
        registroView.getTxtPorcentajeComision()
                .setVisible(true);
    }

    private void guardarEmpleado() {
        try {
            int idEmpleado = Integer.parseInt(
                    registroView.getTxtIdEmpleado().getText()
            );
            String nombreEmpleado =
                    registroView.getTxtNombreEmpleado().getText();
            String apellidoEmpleado =
                    registroView.getTxtApellidoEmpleado().getText();
            String tipo =
                    registroView.getCmbTipoEmpleado().getValue();
            if (tipo == null) {
                JOptionPane.showMessageDialog(
                        null,
                        "Seleccione un tipo de empleado."
                );
                return;
            }

            Empleado empleado = null;
            switch (tipo) {
                case "Asalariado":
                    double sueldoMensual = Double.parseDouble(
                            registroView.getTxtSueldoMensual().getText()
                    );
                    empleado = new Asalariado(
                            idEmpleado,
                            nombreEmpleado,
                            apellidoEmpleado,
                            sueldoMensual
                    );
                    break;
                case "Por Horas":
                    double costoHora = Double.parseDouble(
                            registroView.getTxtCostoHora().getText()
                    );
                    double horasTrabajadas = Double.parseDouble(
                            registroView.getTxtHorasTrabajadas().getText()
                    );
                    empleado = new PorHoras(
                            idEmpleado,
                            nombreEmpleado,
                            apellidoEmpleado,
                            costoHora,
                            horasTrabajadas
                    );
                    break;
                case "Comisionista":
                    double ventasTotales = Double.parseDouble(
                            registroView.getTxtVentasTotales().getText()
                    );
                    double porcentajeComision = Double.parseDouble(
                            registroView.getTxtPorcentajeComision().getText()
                    );
                    empleado = new Comisionista(
                            idEmpleado,
                            nombreEmpleado,
                            apellidoEmpleado,
                            ventasTotales,
                            porcentajeComision
                    );
                    break;
            }
            
        AppDate.getListaEmpleados().add(empleado);
        new ResumenController(
                ResumenView.getInstanciaResumenView()
        ).cargarEmpleados();
        
        JOptionPane.showMessageDialog(
                null,
                "Empleado registrado correctamente."
        );
        
        limpiarFormulario();
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(
                null,
                "Ingrese valores numéricos correctos."
        );
    }
}

    private void limpiarFormulario(){
        registroView.getTxtIdEmpleado()
                .clear();
        registroView.getTxtNombreEmpleado()
                .clear();
        registroView.getTxtApellidoEmpleado()
                .clear();
        registroView.getTxtSueldoMensual()
                .clear();
        registroView.getTxtCostoHora()
                .clear();
        registroView.getTxtHorasTrabajadas()
                .clear();
        registroView.getTxtVentasTotales()
                .clear();
        registroView.getTxtPorcentajeComision()
                .clear();
        registroView.getCmbTipoEmpleado()
                .setValue(null);
        ocultarCampos();
    }
}