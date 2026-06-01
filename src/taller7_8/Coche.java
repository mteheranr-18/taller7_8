/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller7_8;

/**
 *
 * @author Miguel
 */
public class Coche extends Vehiculo {

        private final int numeroPuertas;

    public Coche(String marca,
                 int velocidadMaxima,
                 int numeroPuertas) {

        super(marca, velocidadMaxima);
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public void mostrarInfo() {

        super.mostrarInfo();
        System.out.println("Puertas: " + numeroPuertas);
    }
}