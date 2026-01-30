package org.example;

import java.util.Objects;

public class Pokemon {
    // Atributos (lo que define a un pokemon)
    private final String nombre;
    private final String movimiento;
    private final String habitat;
    private final int nivel;
    // Constructor: para crear al pokemon con sus datos
    public Pokemon(String nombre, String movimiento, String habitat, int nivel) {
        this.nombre = nombre;
        this.movimiento = movimiento;
        this.habitat = habitat;
        this.nivel = nivel;
    }
    public String getNombre() {return nombre;}
    public String getMovimiento() {return movimiento;}
    public String getHabitat() {return habitat;}
    public int getNivel() {return nivel;}
    @Override public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pokemon pokemon = (Pokemon) o;
        return nivel == pokemon.nivel && Objects.equals(nombre, pokemon.nombre) && Objects.equals(movimiento, pokemon.movimiento) && Objects.equals(habitat, pokemon.habitat);}
    @Override public int hashCode() {
        return Objects.hash(nombre, movimiento, habitat, nivel);}
    @Override
    public String toString() {
        return "Pokemon{" +
                "nombre='" + nombre + '\'' +
                ", movimiento='" + movimiento + '\'' +
                ", habitat='" + habitat + '\'' +
                ", nivel=" + nivel +
                '}';
    }
}