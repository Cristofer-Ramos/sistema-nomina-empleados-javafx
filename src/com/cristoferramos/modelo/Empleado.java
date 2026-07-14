/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.modelo;

/**
 *
 * @author Cristofer Ramos
 */
public abstract class Empleado{
    
    private int idEmpleado;
    private String nombreEmpleado;
    private String apellidoEmpleado;

    public Empleado(){
    }

    public Empleado(int idEmpleado, String nombreEmpleado, String apellidoEmpleado){
        this.idEmpleado = idEmpleado;
        this.nombreEmpleado = nombreEmpleado;
        this.apellidoEmpleado = apellidoEmpleado;
    }

    public int getIdEmpleado(){
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado){
        this.idEmpleado = idEmpleado;
    }

    public String getNombreEmpleado(){
        return nombreEmpleado;
    }

    public void setNombreEmpleado(String nombreEmpleado){
        this.nombreEmpleado = nombreEmpleado;
    }

    public String getApellidoEmpleado(){
        return apellidoEmpleado;
    }

    public void setApellidoEmpleado(String apellidoEmpleado){
        this.apellidoEmpleado = apellidoEmpleado;
    }

    public abstract double calcularSueldo();

    @Override
    public abstract String toString();
}
