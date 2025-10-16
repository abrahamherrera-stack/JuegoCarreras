/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Abraham
 */
public class Auto {
    private String marca;
    private String modelo;
    private int velocidadMax;
    private int potencia;

    public Auto(String marca, String modelo, int velocidadMax, int potencia) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidadMax = velocidadMax;
        this.potencia = potencia;
    }

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getVelocidadMax() { return velocidadMax; }
    public int getPotencia() { return potencia; }

    @Override
    public String toString() {
        return marca + " " + modelo;
    }
}
