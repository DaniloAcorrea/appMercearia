package dao;

import model.Produtos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class EstoqueDAO {
    private Connection connection;

    public EstoqueDAO(Connection connection) {
        this.connection = connection;
    }

    public void adicionarAoEstoque(int codBarras, int quantidade) throws SQLException {
        String sql = "INSERT INTO estoque (cod_barras, quantidade) VALUES (?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, codBarras);
            stmt.setInt(2, quantidade);
            stmt.executeUpdate();
        }
    }

    public void atualizarQuantidade(int codBarras, int novaQuantidade) throws SQLException {
        String sql = "UPDATE estoque SET quantidade = ? WHERE cod_barras = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, novaQuantidade);
            stmt.setInt(2, codBarras);
            stmt.executeUpdate();
        }
    }

    public int getQuantidade(int codBarras) throws SQLException {
        String sql = "SELECT quantidade FROM estoque WHERE cod_barras = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, codBarras);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("quantidade");
            }
            return 0;
        }
    }

    public void removerDoEstoque(int codBarras, int quantidade) throws SQLException {
        String sql = "DELETE FROM estoque WHERE cod_barras = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, codBarras);
            stmt.executeUpdate();
        }
    }

    public int verificarQuantidade(int produtoId) {
        String sql = "SELECT quantidade FROM estoque WHERE cod_barras = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, produtoId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("quantidade");
            }
            return 0;
        } catch (SQLException e) {
            System.out.println("Erro ao verificar quantidade do estoque: " + e.getMessage());
            return 0;
        }
    }

    public List<Produtos> listarProdutosEmEstoque() {

        return List.of();
    }
}
