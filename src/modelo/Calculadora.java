/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ASUS
 */
public class Calculadora {
    private int dividendo;
    private int divisor;

    public Calculadora() {
    }

    public Calculadora(int dividendo, int divisor) {
        this.dividendo = dividendo;
        this.divisor = divisor;
    }

    public int getDividendo() { return dividendo; }
    public void setDividendo(int dividendo) { this.dividendo = dividendo; }

    public int getDivisor() { return divisor; }
    public void setDivisor(int divisor) { this.divisor = divisor; }

    public int dividir() {
        return this.dividendo / this.divisor;
    }
}