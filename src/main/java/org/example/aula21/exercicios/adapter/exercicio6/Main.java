package org.example.aula21.exercicios.adapter.exercicio6;

public class Main {
    public static void main(String[] args) {
        PayPalAPI apiExterna = new PayPalAPI();

        // Pagamento pagamentoInvalido = new PayPalAPI(); Erro de compilação: tipos incompatíveis

        Pagamento pagamentoValidado = new PayPalAdapter(apiExterna);
        pagamentoValidado.pagar();
    }
}
