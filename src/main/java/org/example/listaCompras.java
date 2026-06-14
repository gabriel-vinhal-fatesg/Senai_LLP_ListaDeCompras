package org.example;

import java.util.ArrayList;
import java.util.List;

public class listaCompras {
    private String nome;
    private List<itemCompra> itens;

    public listaCompras(String nome) {
        this.nome = nome;
        this.itens = new ArrayList<>();
    }

    public String getNome() { return nome; }
    public List<itemCompra> getItens() { return itens; }

    public void adicionarItem(itemCompra item) {
        this.itens.add(item);
    }

    public double calcularTotalLista() {
        double total = 0;
        for (itemCompra item : itens) {
            total += item.getTotalItem();
        }
        return total;
    }

    public int getQuantidadeTotalItensComprados() {
        int total = 0;
        for (itemCompra item : itens) {
            if (item.getPrecoUnitario() > 0) {
                total += item.getQuantidadeComprada();
            }
        }
        return total;
    }
}