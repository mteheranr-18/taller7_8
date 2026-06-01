/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller7_8;

/**
 *
 * @author Miguel
 */
public class MainGerente {

    public static void main(String[] args) {

        Empleado emp =
                new Empleado("Carlos",2500000);

        Gerente gerente =
                new Gerente("Laura",
                            5000000,
                            "Tecnología");

        emp.mostrarDetalles();

        System.out.println();

        gerente.mostrarDetalles();
    }
}