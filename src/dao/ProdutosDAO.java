package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Produtos;

public class ProdutosDAO {
    private Connection connection;

    public ProdutosDAO(Connection connection) {
        this.connection = connection;
    }

    public void inserirProduto(Produtos produto) throws SQLException {
        String sql = "INSERT INTO produtos (cod_barras, nome, preco, qtd_estoque) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, produto.getCodBarras());
            stmt.setString(2, produto.getNome());
            stmt.setDouble(3, produto.getPreco());
            stmt.setInt(4, produto.getQuantidade());
            stmt.executeUpdate();
        }
    }

    public void atualizarProduto(Produtos produto) throws SQLException {
        String sql = "UPDATE produtos SET nome = ?, preco = ?, qtd_estoque = ? WHERE cod_barras = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, produto.getNome());
            stmt.setDouble(2, produto.getPreco());
            stmt.setInt(3, produto.getQuantidade());
            stmt.setInt(4, produto.getCodBarras());
            stmt.executeUpdate();
        }
    }

    public void deletarProduto(int codBarras) throws SQLException {
        String sql = "DELETE FROM produtos WHERE cod_barras = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, codBarras);
            stmt.executeUpdate();
        }
    }

    public Produtos buscarPorCodBarras(int codBarras) throws SQLException {
        String sql = "SELECT * FROM produtos WHERE cod_barras = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, codBarras);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Produtos(
                        rs.getInt("cod_barras"),
                        rs.getInt("cod_barras"), rs.getString("nome"),
                        rs.getDouble("preco"),
                        rs.getInt("qtd_estoque")
                );
            }
            return null;
        }
    }

    public List<Produtos> listarTodos() throws SQLException {
        List<Produtos> produtos = new ArrayList<>();
        String sql = "SELECT * FROM produtos";
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                produtos.add(new Produtos(
                        rs.getInt("cod_barras"),
                        rs.getInt("cod_barras"), rs.getString("nome"),
                        rs.getDouble("preco"),
                        rs.getInt("qtd_estoque")
                ));
            }
        }
        return produtos;
    }

    public List<Produtos> listarProdutos() {

        return List.of();
    }
}
