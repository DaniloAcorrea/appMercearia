package view;

import dao.EstoqueDAO;
import dao.ProdutosDAO;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import model.Estoque;
import model.Produtos;

import java.sql.Connection;
import java.sql.SQLException;

import static javax.swing.UIManager.getInt;
import static util.Conexao.getConnection;

public class CadCadastro extends Application {
    private Estoque estoque;
    private ProdutosDAO produtosDAO;
    private EstoqueDAO estoqueDAO;

    public static void main(String[] args) {
        launch(args);
    }

    public CadCadastro() {
        this.estoque = new Estoque();
        Connection conn = getConnection();
        this.produtosDAO = new ProdutosDAO(conn);
        this.estoqueDAO = new EstoqueDAO(conn);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Cadastro de Produto");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        Label barcodeLabel = new Label("Código de Barras:");
        grid.add(barcodeLabel, 0, 1);
        TextField barcodeField = new TextField();
        grid.add(barcodeField, 1, 1);

        Label nameLabel = new Label("Nome:");
        grid.add(nameLabel, 0, 2);
        TextField nameField = new TextField();
        grid.add(nameField, 1, 2);

        Label priceLabel = new Label("Preço:");
        grid.add(priceLabel, 0, 3);
        TextField priceField = new TextField();
        grid.add(priceField, 1, 3);

        Label quantityLabel = new Label("Quantidade:");
        grid.add(quantityLabel, 0, 4);
        TextField quantityField = new TextField();
        grid.add(quantityField, 1, 4);

        Button saveBtn = new Button("Salvar");
        saveBtn.setOnAction(e -> {
            try {
                Produtos produto = new Produtos(
                        Integer.parseInt(barcodeField.getText()),
                        nameField.getText(),
                        Double.parseDouble(priceField.getText()),
                        Integer.parseInt(quantityField.getText())
                );
                produtosDAO.inserirProduto(produto);
                estoqueDAO.adicionarAoEstoque(produto.getCodBarras(), produto.getQuantidade());

                barcodeField.clear();
                nameField.clear();
                priceField.clear();
                quantityField.clear();

                Alert alert = new Alert(AlertType.INFORMATION);
                alert.setTitle("Sucesso");
                alert.setHeaderText(null);
                alert.setContentText("Produto cadastrado com sucesso!");
                alert.showAndWait();
            } catch (NumberFormatException ex) {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Erro");
                alert.setHeaderText(null);
                alert.setContentText("Dados inválidos! Por favor, verifique os valores informados.");
                alert.showAndWait();
            } catch (SQLException ex) {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Erro");
                alert.setHeaderText(null);
                alert.setContentText("Erro ao salvar no banco de dados: " + ex.getMessage());
                alert.showAndWait();
            }
        });

        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(grid, saveBtn);
        vbox.setAlignment(Pos.CENTER);

        Scene scene = new Scene(vbox, 400, 300);
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.F2) {
                primaryStage.close();
            }
        });

        primaryStage.setScene(scene);
    }
}