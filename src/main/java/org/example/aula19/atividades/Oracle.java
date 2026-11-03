package org.example.aula19.atividades;

public class Oracle implements BancoDeDados{
    private int numero;

    @Override
    public String chamarBanco() {
        System.out.println("O Banco conectado é o Oracle");
        return "";
    }

    @Override
    public int getNumero() {
        return this.numero;
    }
}
