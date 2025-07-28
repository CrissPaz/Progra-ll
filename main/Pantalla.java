/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author crist
 */
public class Pantalla {
    private boolean encendida = false;

    public void encender() {
        encendida = true;
        System.out.println("Pantalla encendida.");
    }

    public void apagar() {
        encendida = false;
        System.out.println("Pantalla apagada.");
    }

    public boolean estaEncendida() {
        return encendida;
    }
}

