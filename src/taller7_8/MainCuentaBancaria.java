/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller7_8;

/**
 *
 * @author Miguel
 */
public class MainCuentaBancaria {

    public static void main(String[] args) {

        CuentaBancaria cuenta =
                new CuentaBancaria("12345",5000,"Ahorros");

        cuenta.mostrarCuenta();

        // ERROR DE COMPILACIÓN
        // System.out.println(cuenta.numeroCuenta);
    }
}