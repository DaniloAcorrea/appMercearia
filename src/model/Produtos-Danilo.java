package model;

import java.util.Objects;

public class Produtos {
    private Integer codBarras;
    private String nome;
    private Double preco;
    private Integer quantidade;

    public Produtos(long codBarras, String nome, Double preco, Integer quantidade) {
        this.codBarras = Math.toIntExact(codBarras);
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }
    public Integer getCodBarras() {
        return codBarras;
    }
    public void setCodBarras(Integer codBarras) {
        this.codBarras = codBarras;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public Double getPreco() {
        return preco;
    }
    public void setPreco(Double preco) {
        this.preco = preco;
    }
    public Integer getQuantidade() {
        return quantidade;
    }
    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Produtos produtos = (Produtos) o;
        return Objects.equals(codBarras, produtos.codBarras) &&
                Objects.equals(nome, produtos.nome) &&
                Objects.equals(preco, produtos.preco) &&
                Objects.equals(quantidade, produtos.quantidade);

    }
}
