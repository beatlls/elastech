package org.example.aula19.atividades;

public class MySql implements BancoDeDados{
    private int numero;
    @Override
    public String chamarBanco() {
        System.out.println("O Banco conectado é o MySql");
        return "";
    }

    @Override
    public int getNumero() {
        return this.numero;
    }
}
