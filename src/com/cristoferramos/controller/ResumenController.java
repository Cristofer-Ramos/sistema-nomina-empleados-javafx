/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.controller;
import com.cristoferramos.modelo.AppDate;
import com.cristoferramos.modelo.Empleado;
import com.cristoferramos.view.ResumenView;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
/**
 *
 * @author Cristofer Ramos
 */
public class ResumenController{
    
    private final ResumenView resumenView;

    public ResumenController(ResumenView resumenView){
        this.resumenView = resumenView;
        construirControladores();
        construirAcciones();
    }

    private void construirControladores(){
        configurarColumnas();
        cargarEmpleados();
    }

    private void construirAcciones(){
        resumenView.getBtnCalcularNomina()
                .setOnAction(e -> calcularNomina());
    }

    private void configurarColumnas(){

        resumenView.getColumnaId()
                .setCellValueFactory(celda ->
                        new SimpleIntegerProperty(
                                celda.getValue().getIdEmpleado()
                        ).asObject());

        resumenView.getColumnaNombre()
                .setCellValueFactory(celda ->
                        new SimpleStringProperty(
                                celda.getValue().getNombreEmpleado()
                        ));

        resumenView.getColumnaApellido()
                .setCellValueFactory(celda ->
                        new SimpleStringProperty(
                                celda.getValue().getApellidoEmpleado()
                        ));

        resumenView.getColumnaTipo()
                .setCellValueFactory(celda ->
                        new SimpleStringProperty(
                                celda.getValue().toString()
                        ));

        resumenView.getColumnaSueldo()
                .setCellValueFactory(celda ->
                        new SimpleDoubleProperty(
                                celda.getValue().calcularSueldo()
                        ).asObject());
    }

 
    public void cargarEmpleados() {
        resumenView.getTablaEmpleados().getItems().clear();
        resumenView.getTablaEmpleados().getItems().addAll(
                AppDate.getListaEmpleados()
        );
    }

    private void calcularNomina() {
        double total = 0;
        for (Empleado empleado : AppDate.getListaEmpleados()) {
            total += empleado.calcularSueldo();
        }
        resumenView.getLblTotalNomina().setText(
                String.format("Total Nómina: Q%.2f", total)
        );
        cargarEmpleados();
    }

}
