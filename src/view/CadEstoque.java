package view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.input.KeyCode;
import model.Produtos;

public class CadEstoque extends Application {
    private TableView<Produtos> tableView;
//    private produtoDAO produtoDAO;
    private Stage stage;

    public CadEstoque(Stage stage) {
        this.stage = stage;
//        this.produtoDAO = new produtoDAO();
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        BorderPane root = new BorderPane();

        Label titulo = new Label("Estoque de Produtos");
        titulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold");
        BorderPane.setAlignment(titulo, Pos.CENTER);
        BorderPane.setMargin(titulo, new Insets(10));

        VBox centerArea = new VBox(10);
        centerArea.setStyle("-fx-background-color: #878588");
        centerArea.setPadding(new Insets(20));

        tableView = new TableView<>();
        tableView.setStyle("-fx-font-size: 14px;");

        TableColumn<Produtos, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Produtos, String> nomeColumn = new TableColumn<>("Nome");
        nomeColumn.setCellValueFactory(new PropertyValueFactory<>("nome"));

        TableColumn<Produtos, Double> precoColumn = new TableColumn<>("Preço");
        precoColumn.setCellValueFactory(new PropertyValueFactory<>("preco"));

        TableColumn<Produtos, Integer> quantidadeColumn = new TableColumn<>("Quantidade");
        quantidadeColumn.setCellValueFactory(new PropertyValueFactory<>("quantidade"));

        tableView.getColumns().addAll(idColumn, nomeColumn, precoColumn, quantidadeColumn);
//        tableView.getItems().addAll(produtoDAO.listarProdutos());

        centerArea.getChildren().add(tableView);

        Label footerLabel = new Label("Pressione F3 para voltar");
        footerLabel.setStyle("-fx-text-fill: #000000; -fx-font-size: 14px");
        VBox footer = new VBox(footerLabel);
        footer.setStyle("-fx-background-color: #6c6a6c");
        footer.setPadding(new Insets(20));
        footer.setAlignment(Pos.CENTER);

        root.setTop(titulo);
        root.setCenter(centerArea);
        root.setBottom(footer);

        Scene scene = new Scene(root);
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.F3) {
                stage.close();
            }
        });

        stage.setTitle("Estoque de Produtos");
        stage.setScene(scene);
        stage.setFullScreen(true);
    }
}
