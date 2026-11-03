package org.example.aula21.exercicios.factory.exercicio3;

public class Main {
    public static void main(String[] args) {
        AnimalFactory fabrica = new AnimalFactory();
        Animal meuCachorro = fabrica.getAnimal("Cachorro");
        Animal meuGato = fabrica.getAnimal("Gato");

        meuGato.emitirSom();
        meuCachorro.emitirSom();
    }
}
