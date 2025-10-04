package main.java.sistemacompras;

import main.java.sistemacompras.domain.CartaoDeCredito;
import main.java.sistemacompras.domain.Cliente;
import main.java.sistemacompras.domain.Compra;
import main.java.sistemacompras.service.SistemaDeCompras;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        // 1. Cadastrar um cliente
        Cliente cliente = new Cliente("João Silva", "12345678900");

        // 2. Adicionar um cartão de crédito ao cliente
        CartaoDeCredito cartao = new CartaoDeCredito("1234-5678-9876-5432", new BigDecimal("5000"));
        SistemaDeCompras.cadastarCartao(cliente, cartao);

        // 3. Realizar compras
        Compra compra1 = new Compra("Notebook", new BigDecimal("2500"));
        Compra compra2 = new Compra("Mouse", new BigDecimal("150"));
        Compra compra3 = new Compra("Teclado", new BigDecimal("200"));

        SistemaDeCompras.realizarCompra(cartao, compra1);
        SistemaDeCompras.realizarCompra(cartao, compra2);
        SistemaDeCompras.realizarCompra(cartao, compra3);

        // 4. Listar compras do cartão
        SistemaDeCompras.listarCompras(cartao);

        // 5. Exibir resumo do cliente
        SistemaDeCompras.exibirResumo(cliente);
    }
}
