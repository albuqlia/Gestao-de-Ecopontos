package edu.fatec.view;

import edu.fatec.control.EcopontoControl;
import edu.fatec.model.Ecoponto;
import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.converter.NumberStringConverter;

public class EcopontoBoundary extends Application {

    private final TextField tfPesquisa = new TextField();
    private final Button btnPesquisar = new Button("🔍 Pesquisar");
    private final Button btnListarTodos = new Button("🔄 Listar Todos");

    private final TextField tfId = new TextField();
    private final TextField tfNome = new TextField();
    private final TextField tfBairro = new TextField();
    private final TextField tfEndereco = new TextField();
    private final TextField tfTipoResiduo = new TextField();
    private final TextField tfCapacidadeMaxima = new TextField();
    private final TextField tfHorarioFuncionamento = new TextField();
    private final ComboBox<String> cbxStatus = new ComboBox<>();

    private final Button btnSalvar = new Button("Salvar");
    private final Button btnLimpar = new Button("Limpar / Novo");
    private final Button btnExcluir = new Button("Remover");

    private final TableView<Ecoponto> table = new TableView<>();
    private final EcopontoControl control = new EcopontoControl();

    @Override
    public void start(Stage stage) {
        BorderPane panePrincipal = new BorderPane();
        panePrincipal.setPadding(new Insets(15));

        HBox boxPesquisa = new HBox(10);
        boxPesquisa.setPadding(new Insets(0, 0, 10, 0));
        boxPesquisa.setAlignment(Pos.CENTER_LEFT);
        tfPesquisa.setPromptText("Digite o nome ou bairro para pesquisar...");
        tfPesquisa.setPrefWidth(350);
        boxPesquisa.getChildren().addAll(new Label("Buscar:"), tfPesquisa, btnPesquisar, btnListarTodos);

        VBox topContainer = new VBox(boxPesquisa);
        panePrincipal.setTop(topContainer);

        configurarTabela();
        panePrincipal.setCenter(table);
        BorderPane.setMargin(table, new Insets(5, 0, 10, 0));

        GridPane gridForm = new GridPane();
        gridForm.setHgap(10);
        gridForm.setVgap(10);
        gridForm.setPadding(new Insets(10, 0, 0, 0));

        tfId.setEditable(false);
        cbxStatus.getItems().addAll("Ativo", "Lotado");
        cbxStatus.setPromptText("Selecione...");

        gridForm.add(new Label("ID:"), 0, 0);
        gridForm.add(tfId, 1, 0);

        gridForm.add(new Label("Nome:"), 0, 1);
        gridForm.add(tfNome, 1, 1);

        gridForm.add(new Label("Bairro:"), 0, 2);
        gridForm.add(tfBairro, 1, 2);

        gridForm.add(new Label("Endereço:"), 0, 3);
        gridForm.add(tfEndereco, 1, 3);

        gridForm.add(new Label("Resíduos:"), 2, 0);
        gridForm.add(tfTipoResiduo, 3, 0);

        gridForm.add(new Label("Capacidade (kg):"), 2, 1);
        gridForm.add(tfCapacidadeMaxima, 3, 1);

        gridForm.add(new Label("Horário:"), 2, 2);
        gridForm.add(tfHorarioFuncionamento, 3, 2);

        gridForm.add(new Label("Status:"), 2, 3);
        gridForm.add(cbxStatus, 3, 3);

        HBox boxBotoes = new HBox(10, btnSalvar, btnExcluir, btnLimpar);
        boxBotoes.setAlignment(Pos.CENTER_RIGHT);
        gridForm.add(boxBotoes, 3, 4);

        panePrincipal.setBottom(gridForm);

        vincularCampos();
        configurarEventos();

        Scene scene = new Scene(panePrincipal, 900, 650);
        stage.setTitle("Gestão e Pesquisa de Ecopontos");
        stage.setScene(scene);
        stage.show();

        try {
            control.carregarTodos();
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Erro", ex.getMessage());
        }
    }

    private void vincularCampos() {
        tfPesquisa.textProperty().bindBidirectional(control.termoBuscaProperty());
        Bindings.bindBidirectional(tfId.textProperty(), control.idProperty(), new NumberStringConverter());
        tfNome.textProperty().bindBidirectional(control.nomeProperty());
        tfBairro.textProperty().bindBidirectional(control.bairroProperty());
        tfEndereco.textProperty().bindBidirectional(control.enderecoProperty());
        tfTipoResiduo.textProperty().bindBidirectional(control.tipoResiduoProperty());
        Bindings.bindBidirectional(tfCapacidadeMaxima.textProperty(), control.capacidadeMaximaProperty(), new NumberStringConverter());
        tfHorarioFuncionamento.textProperty().bindBidirectional(control.horarioFuncionamentoProperty());
        cbxStatus.valueProperty().bindBidirectional(control.statusProperty());
    }

    private void configurarTabela() {
        TableColumn<Ecoponto, Long> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Ecoponto, String> colNome = new TableColumn<>("Nome Ecoponto");
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));

        TableColumn<Ecoponto, String> colBairro = new TableColumn<>("Bairro");
        colBairro.setCellValueFactory(new PropertyValueFactory<>("bairro"));

        TableColumn<Ecoponto, String> colEndereco = new TableColumn<>("Endereço");
        colEndereco.setCellValueFactory(new PropertyValueFactory<>("endereco"));

        TableColumn<Ecoponto, String> colTipo = new TableColumn<>("Resíduos");
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipoResiduo"));

        TableColumn<Ecoponto, Double> colCapacidade = new TableColumn<>("Capacidade (kg)");
        colCapacidade.setCellValueFactory(new PropertyValueFactory<>("capacidadeMaxima"));

        TableColumn<Ecoponto, String> colHorario = new TableColumn<>("Horário");
        colHorario.setCellValueFactory(new PropertyValueFactory<>("horarioFuncionamento"));

        TableColumn<Ecoponto, String> colStatus = new TableColumn<>("Status");
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        table.getColumns().addAll(colId, colNome, colBairro, colEndereco, colTipo, colCapacidade, colHorario, colStatus);
        table.setItems(control.getLista());

        table.getSelectionModel().selectedItemProperty().addListener((obs, antigo, novo) -> {
            if (novo != null) {
                control.setEntity(novo);
            }
        });
    }

    private void configurarEventos() {
        btnPesquisar.setOnAction(e -> {
            try {
                control.pesquisar();
            } catch (Exception ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Falha na pesquisa: " + ex.getMessage());
            }
        });

        btnListarTodos.setOnAction(e -> {
            try {
                control.termoBuscaProperty().set("");
                control.carregarTodos();
            } catch (Exception ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Erro", ex.getMessage());
            }
        });

        btnSalvar.setOnAction(e -> {
            try {
                control.salvar();
                mostrarAlerta(Alert.AlertType.INFORMATION, "Sucesso", "Ecoponto gravado!");
            } catch (Exception ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Erro", ex.getMessage());
            }
        });

        btnExcluir.setOnAction(e -> {
            Ecoponto selecionado = table.getSelectionModel().getSelectedItem();
            if (selecionado != null) {
                try {
                    control.excluir(selecionado);
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Removido", "Registro excluído!");
                } catch (Exception ex) {
                    mostrarAlerta(Alert.AlertType.ERROR, "Erro", ex.getMessage());
                }
            }
        });

        btnLimpar.setOnAction(e -> {
            control.limparCampos();
            table.getSelectionModel().clearSelection();
        });
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String msg) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}