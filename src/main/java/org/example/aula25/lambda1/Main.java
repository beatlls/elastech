package org.example.aula25.lambda1;

public class Main {
    public static void main(String[] args) {
        //Interface Impressora com void imprimir(String texto).
        //Crie duas variáveis diferentes desse tipo usando duas lambdas — uma que imprime o texto em maiúsculo, outra que imprime em minúsculo. Chame as duas.


        Impressora impressoraMaiusculo = (texto) -> System.out.println(texto.toUpperCase());

        Impressora impressoraMinusculo = (texto) -> System.out.println(texto.toLowerCase());

        impressoraMinusculo.imprimir("Bom dia!");
        impressoraMaiusculo.imprimir("Boa noite!");
    }

}
