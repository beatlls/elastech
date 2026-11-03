package org.example.aula25.lambda2;

public class Main {
    public static void main(String[] args) {
        //Interface Calculo com int calcular(int a, int b).
        //Crie três lambdas: soma, multiplicação e a que retorna o maior dos dois. Chame as três e imprima os resultados.

        Calculo somar = (a, b) -> a + b;
        Calculo multiplicar = (a, b) -> a * b;
        Calculo maiorDosDois = (a, b) -> Math.max(a,b);

        System.out.println(somar.calcular(3, 5));
        System.out.println(multiplicar.calcular(3, 5));
        System.out.println(maiorDosDois.calcular(3, 5));


        //Interface Acao com void executar().
        //Crie um metodo static void repetir(Acao acao) que chama acao.executar() duas vezes.
        //No main, chame repetir passando uma lambda que imprime "oi".
        //Repare que você não cria variável, a lambda vai direto como argumento.
        repetir(() -> System.out.println("Oi!"));
    }

    static void repetir(Acao acao) {
        acao.executar();
        acao.executar();
    }
}
