package edu.fatec.view;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MenuBoundary extends Application {

    private BorderPane mainPane = new BorderPane();

    @Override
    public void start(Stage stage) throws Exception {
        MenuBar menuBar = new MenuBar();

        Menu menuCadastros = new Menu("Cadastros");
        MenuItem itemEcoponto = new MenuItem("Gestão de Ecopontos");
        MenuItem itemRegistroColeta = new MenuItem("Registros de Coleta");
        MenuItem itemSair = new MenuItem("Sair / Logout");

        menuCadastros.getItems().addAll(itemEcoponto, itemRegistroColeta, new SeparatorMenuItem(), itemSair);
        menuBar.getMenus().add(menuCadastros);

        itemEcoponto.setOnAction(e -> {
            try {
                EcopontoBoundary ecopontoBoundary = new EcopontoBoundary();
                ecopontoBoundary.start(new Stage());
            } catch (Exception ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Erro ao abrir Ecopontos: " + ex.getMessage());
            }
        });

        itemRegistroColeta.setOnAction(e -> {
            try {
                RegistroColetaBoundary coletaBoundary = new RegistroColetaBoundary();
                coletaBoundary.start(new Stage());
            } catch (Exception ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Erro ao abrir Registros de Coleta: " + ex.getMessage());
            }
        });

        itemSair.setOnAction(e -> {
            stage.close(); // Fecha o Menu Principal
            try {
                LoginBoundary loginBoundary = new LoginBoundary();
                loginBoundary.start(new Stage());
            } catch (Exception ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Erro ao retornar para o Login: " + ex.getMessage());
            }
        });

        Label lblTitulo = new Label("SISTEMA DE GESTÃO DE ECOPONTOS");
        lblTitulo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label lblInstrucao = new Label("Utilize o menu superior \"Cadastros\" para navegar entre as funcionalidades.");
        lblInstrucao.setStyle("-fx-font-size: 14px; -fx-text-fill: #555555;");

        VBox centro = new VBox(15, lblTitulo, lblInstrucao);
        centro.setAlignment(Pos.CENTER);

        mainPane.setTop(menuBar);
        mainPane.setCenter(centro);

        Scene scene = new Scene(mainPane, 800, 500);
        stage.setTitle("Sistema Ecoponto - Painel Principal");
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
