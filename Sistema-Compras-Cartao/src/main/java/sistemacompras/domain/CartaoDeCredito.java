package main.java.sistemacompras.domain;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CartaoDeCredito {

    String numeroCartao;
    BigDecimal limite;
    BigDecimal saldoDisponivel;
    List<Compra> compras;

    public CartaoDeCredito(String numeroCartao, BigDecimal limite) {
        this.numeroCartao = numeroCartao;
        this.limite = limite;
        this.saldoDisponivel = limite;
        this.compras = new ArrayList<>();
    }

    public boolean realizarCompra(Compra compra) {
        if (compra.getValor().compareTo(this.saldoDisponivel) > 0) {
            System.out.println("Compra Negada: Saldo insuficiente");
            return false;
        }

        this.saldoDisponivel = this.saldoDisponivel.subtract(compra.getValor());
        this.compras.add(compra);
        System.out.println("Compra Realizada com sucesso");
        return true;
    }

    public List<Compra> getCompras() {
        return compras;
    }

    public BigDecimal getSaldoDisponivel() {
        return saldoDisponivel;
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }
}
