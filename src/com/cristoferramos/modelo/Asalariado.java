/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.modelo;

/**
 *
 * @author Cristofer Ramos
 */
public class Asalariado extends Empleado{
    private double sueldoMensual;
    
    public Asalariado(){
    }

    public Asalariado(int idEmpleado, String nombreEmpleado, String apellidoEmpleado, double sueldoMensual){
        super(idEmpleado, nombreEmpleado, apellidoEmpleado);
        this.sueldoMensual = sueldoMensual;
    }

    public double getSueldoMensual(){
        return sueldoMensual;
    }

    public void setSueldoMensual(double sueldoMensual){
        this.sueldoMensual = sueldoMensual;
    }
    
    @Override
    public double calcularSueldo(){
        return sueldoMensual;
    }

    @Override
    public String toString(){
        return "Asalariado";
    }
}