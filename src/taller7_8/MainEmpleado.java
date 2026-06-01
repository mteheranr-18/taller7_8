/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller7_8;

/**
 *
 * @author Miguel
 */
public class MainEmpleado {

    public static void main(String[] args) {

        Empleado emp1 = new Empleado("Juan", 2500000);

        System.out.println(emp1.nombre);

        emp1.mostrarInfo();
    }
}