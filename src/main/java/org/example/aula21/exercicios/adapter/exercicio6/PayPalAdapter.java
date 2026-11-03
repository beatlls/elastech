package org.example.aula21.exercicios.adapter.exercicio6;

public class PayPalAdapter implements Pagamento{
    private PayPalAPI api;

    public PayPalAdapter(PayPalAPI api) {
        this.api = api;
    }

    @Override
    public void pagar() {
        api.sendPayment();
    }
}
