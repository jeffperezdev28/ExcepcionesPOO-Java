/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.GestorArreglo;

/**
 *
 * @author ASUS
 */
public class MainEjercicio2 {
    public static void main(String[] args) {
        GestorArreglo gestor = new GestorArreglo();

        try {
            String dato = gestor.obtenerElemento(5);
            System.out.println("Elemento encontrado: " + dato);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: El índice solicitado no existe en el arreglo.");
        } finally {
            System.out.println("Operación de lectura finalizada");
        }
    }
}