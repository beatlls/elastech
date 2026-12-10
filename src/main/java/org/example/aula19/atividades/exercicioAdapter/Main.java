package org.example.aula19.atividades.exercicioAdapter;

public class Main {
    public static void main(String[] args) {

        Pagamento pagamento = new PayPalAdapter(new PayPalAPI());
        pagamento.pagar();
    }
}