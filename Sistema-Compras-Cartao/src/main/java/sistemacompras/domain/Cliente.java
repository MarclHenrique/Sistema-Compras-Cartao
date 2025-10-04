package main.java.sistemacompras.domain;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    String nome;
    String cpf;
    List<CartaoDeCredito> cartoes;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.cartoes = new ArrayList<>();
    }

    public void setCartoes(CartaoDeCredito cartao) {
        this.cartoes.add(cartao);
    }

    public List<CartaoDeCredito> getCartoes() {
        return cartoes;
    }

}
