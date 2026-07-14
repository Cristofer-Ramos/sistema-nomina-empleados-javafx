/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.modelo;

/**
 *
 * @author Cristofer Ramos
 */
public class Comisionista extends Empleado{
    private double ventasTotales;
    private double porcentajeComision;

    public Comisionista() {}

    public Comisionista(int idEmpleado, String nombreEmpleado, String apellidoEmpleado, double ventasTotales, double porcentajeComision){
        super(idEmpleado, nombreEmpleado, apellidoEmpleado);
        this.ventasTotales = ventasTotales;
        this.porcentajeComision = porcentajeComision;
    }

    public double getVentasTotales(){
        return ventasTotales;
    }

    public void setVentasTotales(double ventasTotales){
        this.ventasTotales = ventasTotales;
    }

    public double getPorcentajeComision(){
        return porcentajeComision;
    }

    public void setPorcentajeComision(double porcentajeComision){
        this.porcentajeComision = porcentajeComision;
    }

    @Override
    public double calcularSueldo(){
        return ventasTotales * (porcentajeComision / 100.0);
    }

    @Override
    public String toString(){
        return "Comisionista";
    }
}