/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author crist
 */
public class Computadora {
    private Pantalla pantalla;
    private Teclado teclado;

    public Computadora(Teclado teclado, Pantalla pantalla) {
        this.teclado = teclado;
        this.pantalla = pantalla;
    }

    public void encender(String teclaPresionada) {
        teclado.escribir("Intentando encender con tecla: " + teclaPresionada);
        if (teclaPresionada.equalsIgnoreCase("F1")) {
            pantalla.encender();
        } else {
            System.out.println("No se encendio la pantalla. Presiona F1 para encender.");
        }
    }
}

