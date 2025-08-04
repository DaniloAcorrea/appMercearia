package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import model.Usuario;

public class TesteConexao {
    private static TesteConexao instance;
    private static final String URL = "jdbc:mysql://localhost/merceariagv";
    private static final String USUARIO = "DBMercearia";
    private static final String SENHA = "Picasso180227*";
    private Connection conexao;

    private TesteConexao() {
    }

    public static TesteConexao getInstance() {
        if (instance == null) {
            instance = new TesteConexao();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        if (conexao == null || conexao.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
            } catch (ClassNotFoundException e) {
                throw new SQLException("Driver MySQL não encontrado: " + e.getMessage());
            }
        }
        return conexao;
    }

    public static void main(String[] args) {
        TesteConexao teste = TesteConexao.getInstance();
        try {
            Connection conn = teste.getConnection();
            System.out.println("Conexão estabelecida com sucesso!");
            conn.close();
        } catch (SQLException e) {
            System.err.println("Erro na conexão: " + e.getMessage());
        }
    }
}
