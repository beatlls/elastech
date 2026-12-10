package org.example.aula19.atividades.exercicioFactory;

public class Main {
    public static void main(String[] args) {
        Animal cachorro = AnimalFactory.getAnimal("cachorro");
        Animal gato = AnimalFactory.getAnimal("gato");

        cachorro.emitirSom();
        gato.emitirSom();
    }
}