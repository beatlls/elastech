package org.example.aula19;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Qual banco você deseja utilizar? Digite: \n 1 para MySQL \n 2 para MongoDB");
        int opcao = sc.nextInt();

        BancoDeDados banco = BancoDeDadosFactory.criar(opcao);

        banco.proibidoBarulhoAposDezHoras();
        /* MySql mySql = new MySql();
        MongoDb mongoDb = new MongoDb();
        BancoDeDados oracle = new MongoDb();
        mongoDb.pessoa = "";
        BancoDeDados mongo = new MongoDb();

        conectarBanco(mongo);
*/
    }

    /* public static void conectarBanco(BancoDeDados bd) {
        System.out.println(bd.proibidoBarulhoAposDezHoras());
    } */
}
