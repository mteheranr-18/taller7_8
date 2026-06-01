/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller7_8;

/**
 *
 * @author Miguel
 */
public class CuentaBancaria {

    private String numeroCuenta;
    private double saldo;

    public String tipoCuenta;

    public CuentaBancaria(String numeroCuenta, double saldo, String tipoCuenta) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.tipoCuenta = tipoCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {

        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            System.out.println("Saldo inválido");
        }
    }

    public void mostrarCuenta() {
        System.out.println("Tipo: " + tipoCuenta);
        System.out.println("Saldo: " + saldo);
    }
}