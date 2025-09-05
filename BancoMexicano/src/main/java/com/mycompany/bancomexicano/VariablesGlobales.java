/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bancomexicano;

/**
 *
 * @author tails
 */
public class VariablesGlobales {
    //Declaración de la variable global cantidad tipo double
    private static double cantidad = 0;
  
    public static double getCantidad() {
        //Metodo para obtener el valor de la variable cantidad
        return cantidad;
    }

    public static void setCantidad(double transaccion) {
        //Metodo para asignarle un nuevo valor a la variable cantidad, ya sea deposito o retiro
        cantidad = transaccion;
    }
}


