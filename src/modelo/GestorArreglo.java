/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ASUS
 */
public class GestorArreglo {
    private String[] elementos = {"Java", "NetBeans", "POO"};

    public String obtenerElemento(int indice) {
        return this.elementos[indice];
    }
}