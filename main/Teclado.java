/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author crist
 */
public class Teclado {
    private String color;
    private String marca;
    private double tamaño;

    public Teclado(double tamaño, String color, String marca) {
        this.tamaño = tamaño;
        this.color = color;
        this.marca = marca;
    }

    public void escribir(String texto) {
        System.out.println("Teclado escribio: " + texto);
    }

    public double getTamaño() {
        return tamaño;
    }

    public String getColor() {
        return color;
    }

    public String getMarca() {
        return marca;
    }
}
