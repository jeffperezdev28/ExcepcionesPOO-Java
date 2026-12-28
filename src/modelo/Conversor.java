/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ASUS
 */
public class Conversor {
    private String texto;

    public Conversor() {
    }

    public Conversor(String texto) {
        this.texto = texto;
    }

    public int convertirAEntero() {
        return Integer.parseInt(this.texto);
    }
}
