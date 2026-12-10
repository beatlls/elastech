package org.example.tdd;

import org.example.tdd.exercicio.CalculadoraDesconto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculadoraDescontoTest {

    @Test
    void naoDeveAplicarDescontoParaCompraMenorQue100DeClienteComum() {

        CalculadoraDesconto calculadora = new CalculadoraDesconto();
        double valorCompra = 50.0;
        boolean clienteVip = false;

        double resultado = calculadora.aplicarDesconto(valorCompra, clienteVip);

        assertEquals(50.0, resultado, 0.001);
    }

    @Test
    void deveAplicar10PorCentoDeDescontoParaClienteVip() {
        CalculadoraDesconto calculadora = new CalculadoraDesconto();
        double valorCompra = 200.0;
        boolean clienteVip = true;

        double resultado = calculadora.aplicarDesconto(valorCompra, clienteVip);

        assertEquals(180.0, resultado, 0.001);
    }

    @Test
    void deveLancarExcecaoQuandoValorDaCompraForNegativoOuZero() {
        CalculadoraDesconto calculadora = new CalculadoraDesconto();
        double valorInvalido = -10.0;

        assertThrows(IllegalArgumentException.class, () -> {
            calculadora.aplicarDesconto(valorInvalido, false);
        });
    }
}
