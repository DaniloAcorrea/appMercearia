package model;

import java.util.Objects;

public class Produtos {
    private int codBarras;
    private String nome;
    private double preco;
    private int quantidade;
    private int id;

    public Produtos(int codBarras, int id, String nome, double preco, int quantidade) {
        this.codBarras = codBarras;
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public Produtos(int codBarras, String text, double preco, int quantidade) {
        this.codBarras = codBarras;
        this.nome = text;
        this.preco = preco;
        this.quantidade = quantidade;
        this.id = id;
    }


    public int getCodBarras() {
        return codBarras;
    }
    public void setCodBarras(int codBarras) {
        this.codBarras = codBarras;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    
    public void setPreco(double preco) {
        this.preco = preco;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Produtos produtos = (Produtos) o;
        return codBarras == produtos.codBarras &&
                id == produtos.id &&
                Double.compare(produtos.preco, preco) == 0 &&
                quantidade == produtos.quantidade &&
                Objects.equals(nome, produtos.nome);
    }
}
