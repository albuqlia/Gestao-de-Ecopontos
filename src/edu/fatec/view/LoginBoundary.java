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

    private TextField tfLogin = new TextField();
    private PasswordField tfSenha = new PasswordField();
    private Button btnEntrar = new Button("Entrar");

    private LoginControl control = new LoginControl();

    @Override
    public void start(Stage stage) {
        tfLogin.textProperty().bindBidirectional(control.loginProperty());
        tfSenha.textProperty().bindBidirectional(control.senhaProperty());

        GridPane gridForm = new GridPane();
        gridForm.setHgap(10);
        gridForm.setVgap(10);
        gridForm.setAlignment(Pos.CENTER);

        gridForm.add(new Label("Usuário:"), 0, 0);
        gridForm.add(tfLogin, 1, 0);

        gridForm.add(new Label("Senha:"), 0, 1);
        gridForm.add(tfSenha, 1, 1);

        gridForm.add(btnEntrar, 1, 2);

        btnEntrar.setOnAction(e -> {
            try {
                if (control.autenticar()) {
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Sucesso",
                            "Bem-vindo(a), " + control.getUsuarioLogado().getNomeUsuario() + "!");

                    stage.close();

                    MenuBoundary menu = new MenuBoundary();
                    menu.start(new Stage());
                }
            } catch (Exception ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Falha de Autenticação", ex.getMessage());
            }
        });

        VBox root = new VBox(15, new Label("ACESSO AO SISTEMA"), gridForm);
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
