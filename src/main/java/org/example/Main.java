package org.example;

import net.datafaker.Faker;

public class Main {
    public static void main(String[] args) {
        Faker faker = new Faker();

        // Creamos al entrenador
        Entrenador entrenador = new Entrenador(faker.name().fullName());

        // Generamos y capturamos 6 pokémon
        for (int i = 0; i < 6; i++) {
            Pokemon p = new Pokemon(
                    faker.pokemon().name(),
                    faker.pokemon().move(),
                    faker.pokemon().location(),
                    faker.number().numberBetween(1, 100)
            );
            entrenador.capturar(p);
        }

        // Mostramos el resultado final
        entrenador.mostrarEquipo();
    }
}
