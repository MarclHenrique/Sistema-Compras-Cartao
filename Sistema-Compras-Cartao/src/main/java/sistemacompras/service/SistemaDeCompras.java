package main.java.sistemacompras.service;

import main.java.sistemacompras.domain.CartaoDeCredito;
import main.java.sistemacompras.domain.Cliente;
import main.java.sistemacompras.domain.Compra;

import java.math.BigDecimal;


public class SistemaDeCompras {

    public static void cadastarCartao(Cliente cliente, CartaoDeCredito cartao) {

        cliente.setCartoes(cartao);
    }

    public static boolean realizarCompra(CartaoDeCredito cartao, Compra compra) {

        return cartao.realizarCompra(compra);
    }

    public static void listarCompras(CartaoDeCredito cartao) {
        for (Compra compra : cartao.getCompras()) {
            System.out.println("Compra:" + compra.getDescricao() + " - valor:" + compra.getValor());
        }
    }

    public static void exibirResumo(Cliente cliente) {
        BigDecimal totalGastos = BigDecimal.ZERO;

        for (CartaoDeCredito cartao : cliente.getCartoes()) {
            BigDecimal gastoCartao = BigDecimal.ZERO;

            for (Compra compra : cartao.getCompras()) {
                gastoCartao = gastoCartao.add(compra.getValor());
            }

            System.out.println("Cartão:" + cartao.getNumeroCartao());
            System.out.println("Gastos:" + gastoCartao);

            totalGastos = totalGastos.add(gastoCartao);
        }

        System.out.println("Total Gastos:" + totalGastos);

    }

}
