/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

/**
 *
 * @author crist
 */
public class Main {
    public static void main(String[] args) {
        Teclado miTeclado = new Teclado(45.0, "Negro", "Logitech");
        Pantalla miPantalla = new Pantalla();

        Computadora miPC = new Computadora(miTeclado, miPantalla);

        // Intento fallido
        miPC.encender("Enter");

        // Intento correcto
        miPC.encender("F1");
    }
}

