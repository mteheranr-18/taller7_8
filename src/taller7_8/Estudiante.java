/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller7_8;

/**
 *
 * @author Miguel
 */
public class Estudiante extends Persona {

    private final String matricula;

    public Estudiante(String nombre,
                      int edad,
                      String matricula) {

        super(nombre, edad);
        this.matricula = matricula;
    }

    @Override
    public void mostrarDetalles() {

        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Matrícula: " + matricula);
    }
}