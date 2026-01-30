package org.example;

import java.util.ArrayList;
import java.util.List;

public class Entrenador {
    //variables
    private String nombre;
    private List<Pokemon> equipo;

    public Entrenador(String nombre) {
        this.nombre = nombre;
        this.equipo = new ArrayList<>();
    }

    public void capturar(Pokemon p) {
        if (equipo.size() < 6) {
            equipo.add(p);
        } else {
            System.out.println("¡El equipo de " + nombre + " ya está lleno!");
        }
    }

    public void mostrarEquipo() {
        System.out.println("--- Entrenador: " + nombre + " ---");
        for (Pokemon p : equipo) {
            System.out.println(p); // Usa el toString() que ya creaste
        }
    }
}