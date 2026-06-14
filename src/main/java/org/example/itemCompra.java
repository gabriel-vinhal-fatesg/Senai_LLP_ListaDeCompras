package org.example;

public class itemCompra {
    private String descricao;
    private String unidade;
    private int quantidadePlanejada;
    private int quantidadeComprada;
    private double precoUnitario;

    public itemCompra(String descricao, String unidade, int quantidadePlanejada) {
        this.descricao = descricao;
        this.unidade = unidade;
        this.quantidadePlanejada = quantidadePlanejada;
        this.quantidadeComprada = 0;
        this.precoUnitario = 0.0;
    }

    public String getDescricao() { return descricao; }
    public String getUnidade() { return unidade; }
    public int getQuantidadePlanejada() { return quantidadePlanejada; }

    public int getQuantidadeComprada() { return quantidadeComprada; }
    public void setQuantidadeComprada(int quantidadeComprada) { this.quantidadeComprada = quantidadeComprada; }

    public double getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(double precoUnitario) { this.precoUnitario = precoUnitario; }

    public double getTotalItem() {
        return this.quantidadeComprada * this.precoUnitario;
    }
}