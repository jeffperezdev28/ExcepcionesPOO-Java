/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.Cajero;
import modelo.SaldoInsuficienteException;

/**
 *
 * @author ASUS
 */
public class MainEjercicio4 {
    public static void main(String[] args) {
        Cajero cajero = new Cajero();
        double saldoActual = 100.0;
        double montoRetiro = 150.0;

        try {
            double nuevoSaldo = cajero.retirar(saldoActual, montoRetiro);
            System.out.println("Retiro exitoso. Nuevo saldo: $" + nuevoSaldo);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error en el cajero: " + e.getMessage());
        }
    }
}