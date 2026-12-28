/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.Conversor;

/**
 *
 * @author ASUS
 */
public class MainEjercicio3 {
    public static void main(String[] args) {
        // Puedes probar cambiando "abc" por null o por "123"
        Conversor conv = new Conversor("abc");

        try {
            int numero = conv.convertirAEntero();
            System.out.println("Número convertido correctamente: " + numero);
        } catch (NumberFormatException | NullPointerException e) {
            System.out.println("Error: El valor ingresado no es un número entero válido.");
        }
    }
}