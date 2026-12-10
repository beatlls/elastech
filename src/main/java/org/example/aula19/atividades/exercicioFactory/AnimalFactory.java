package org.example.aula19.atividades.exercicioFactory;

public class AnimalFactory {
    public static Animal getAnimal(String tipo) {
        if (tipo == null) {
            return null;
        }
        if (tipo.equalsIgnoreCase("cachorro")) {
            return new Cachorro();
        }
        if (tipo.equalsIgnoreCase("gato")) {
            return new Gato();
        }
        throw new IllegalArgumentException("Tipo de animal desconhecido: " + tipo);
    }
}
