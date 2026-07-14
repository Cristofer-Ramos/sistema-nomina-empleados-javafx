/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cristoferramos.modelo;
import java.util.ArrayList;

/**
 *
 * @author Cristofer Ramos
 */
public class AppDate{
    private static final ArrayList<Empleado> listaEmpleados = new ArrayList<>();
    private AppDate(){}
    public static ArrayList<Empleado> getListaEmpleados(){
        return listaEmpleados;
    }
}
