package org.example.aula19.singleton;

public class Celular {
    static private Celular instancia;

    private Celular() {

    }

    public static Celular getInstance() {
        instancia = new Celular();
        return instancia;
    }
}
