/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.modelo;

/**
 *
 * @author Cristofer Ramos
 */
public class PorHoras extends Empleado{
    private double costoHora;
    private double horasTrabajadas;

    public PorHoras(){}

    public PorHoras(int idEmpleado, String nombreEmpleado, String apellidoEmpleado, double costoHora, double horasTrabajadas){
        super(idEmpleado, nombreEmpleado, apellidoEmpleado);
        this.costoHora = costoHora;
        this.horasTrabajadas = horasTrabajadas;
    }
    
    public double getCostoHora(){
        return costoHora;
    }

    public void setCostoHora(double costoHora){
        this.costoHora = costoHora;
    }

    public double getHorasTrabajadas(){
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(double horasTrabajadas){
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public double calcularSueldo(){
        return costoHora * horasTrabajadas;
    }

    @Override
    public String toString(){
        return "Por Horas";
    }
}
