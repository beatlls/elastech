package org.example.aula21.exercicios.factory.exercicio3;


public class AnimalFactory {

    public Animal getAnimal(String tipo) {
        if (tipo.equalsIgnoreCase("cachorro")) {
            return new Cachorro();
        } else if (tipo.equalsIgnoreCase("gato")){
            return new Gato();
        }
        return null;
    }
}
