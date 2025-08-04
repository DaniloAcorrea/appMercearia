package view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;


/**
 * Main application window for user management interface.
 */
public class CadUsuario extends Application {
    private static final String WINDOW_TITLE = "Mercearia";

    public static void main(String[] args) {
        launch(args);
    }

    private Stage cadCadastroStage;
    private Stage mainStage;
    private CadEstoque cadEstoque;

    public CadUsuario() throws Exception {
        this.cadCadastroStage = new Stage();
        this.cadEstoque = new CadEstoque(new Stage());
    }

    @Override
    public void start(Stage janela) throws Exception {
        this.mainStage = janela;
        initializeStage(janela);
    }

    public void initializeStage(Stage janela) throws Exception {
        janela.setTitle(WINDOW_TITLE);

        BorderPane root = new BorderPane();

        Label titulo = new Label("Mercearia");
        titulo.setStyle("-fx-font-size: 24px; -fx-font-weight: bold");

        VBox esquerdaArea = new VBox(10);
        esquerdaArea.setStyle("-fx-background-color: #878588");
        esquerdaArea.setPrefWidth(1100);

        VBox direitaArea = new VBox(10);
        direitaArea.setStyle("-fx-background-color: #878588");
        direitaArea.setMinWidth(200);
        HBox.setHgrow(direitaArea, javafx.scene.layout.Priority.ALWAYS);

        HBox centerArea = new HBox(0);
        Separator separator = new Separator(Orientation.VERTICAL);
        separator.setStyle("-fx-background-color: #ffffff; -fx-min-width: 2;");
        centerArea.getChildren().addAll(esquerdaArea, separator, direitaArea);

        HBox checkoutArea = new HBox(15);
        Label checkoutLabel = new Label("aperte F2 para cadastrar um produto");
        checkoutLabel.setStyle("-fx-text-fill: #000000; -fx-font-size: 14px");
        checkoutLabel.setAlignment(Pos.BOTTOM_RIGHT);
        checkoutArea.getChildren().add(checkoutLabel);
        checkoutArea.setPadding(new Insets(70));
        checkoutArea.setStyle("-fx-background-color: #6c6a6c");


        root.setTop(titulo);
        root.setCenter(centerArea);
        root.setBottom(checkoutArea);

        BorderPane.setAlignment(titulo, Pos.CENTER);
        BorderPane.setMargin(titulo, new Insets(10));

        Scene scene = new Scene(root, 800, 600);
        scene.setOnKeyPressed(event -> {
            try {
                handleKeyPress(event, janela);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        janela.setScene(scene);
        janela.setFullScreen(true);
        janela.show();
    }


    private void handleKeyPress(KeyEvent event, Stage stage) throws Exception {
        try {
            if (event.getCode() == KeyCode.F2) {
                CadCadastro cadastro = new CadCadastro();
                cadastro.start(cadCadastroStage);
                cadCadastroStage.show();
            } else if (event.getCode() == KeyCode.F3) {
                if (stage == mainStage) {
                    cadEstoque.start(stage);
                } else {
                    initializeStage(mainStage);
                    mainStage.show();
                }
            }
        } catch (Exception e) {
            System.err.println("Error handling key press: " + e.getMessage());
        }
    }

}
