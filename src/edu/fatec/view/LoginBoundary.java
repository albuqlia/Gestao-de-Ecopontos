package edu.fatec.view;
import edu.fatec.control.LoginControl;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginBoundary extends Application {

    private TextField txtLogin = new TextField();
    private PasswordField txtSenha = new PasswordField();
    private Button btnEntrar = new Button("Entrar");

    private LoginControl control = new LoginControl();

    @Override
    public void start(Stage stage) {
        // Binding com o Control
        txtLogin.textProperty().bindBidirectional(control.loginProperty());
        txtSenha.textProperty().bindBidirectional(control.senhaProperty());

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);

        grid.add(new Label("Usuário:"), 0, 0);
        grid.add(txtLogin, 1, 0);

        grid.add(new Label("Senha:"), 0, 1);
        grid.add(txtSenha, 1, 1);

        grid.add(btnEntrar, 1, 2);

        btnEntrar.setOnAction(e -> {
            try {
                if (control.autenticar()) {
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Sucesso",
                            "Bem-vindo(a), " + control.getUsuarioLogado().getNomeUsuario() + "!");

                    // Fecha a janela de login
                    stage.close();

                    MenuBoundary menu = new MenuBoundary();
                    menu.start(new Stage());
                }
            } catch (Exception ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Falha de Autenticação", ex.getMessage());
            }
        });

        VBox root = new VBox(15, new Label("ACESSO AO SISTEMA"), grid);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding: 25px;");

        Scene scene = new Scene(root, 350, 220);
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensagem) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
