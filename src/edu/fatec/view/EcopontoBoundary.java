package edu.fatec.view;

import edu.fatec.model.Ecoponto;
import edu.fatec.control.EcopontoControl;
import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.converter.NumberStringConverter;

public class EcopontoBoundary extends Application {

    private final TextField tfId = new TextField();
    private final TextField tfNome = new TextField();
    private final TextField tfBairro = new TextField();
    private final TextField tfEndereco = new TextField();
    private final TextField tfTipoResiduo = new TextField();
    private final TextField tfCapacidadeMaxima = new TextField();
    private final TextField tfHorarioFuncionamento = new TextField();
    private final ComboBox<String> cbxStatus = new ComboBox<>();
    private final Button btnSalvar = new Button("Salvar");
    private final Button btnPesquisar = new Button("Pesquisar");
    private final Button btnLimpar = new Button("Limpar");
    private final Button btnExcluir = new Button("Excluir");
    private final TableView<Ecoponto> table = new TableView<>();
    private final EcopontoControl control = new EcopontoControl();

    @Override
    public void start(Stage stage) throws Exception {
        BorderPane panePrincipal = new BorderPane();
        panePrincipal.setPadding(new Insets(15));
        vincularCampos();

        GridPane gridForm = new GridPane();
        gridForm.setHgap(10);
        gridForm.setVgap(10);
        gridForm.setPadding(new Insets(10));

        gridForm.add(new Label("ID:"), 0, 0);
        gridForm.add(tfId, 1, 0);
        tfId.setEditable(false);

        gridForm.add(new Label("Nome:"), 0, 1);
        gridForm.add(tfNome, 1, 1);

        gridForm.add(new Label("Bairro:"), 0, 2);
        gridForm.add(tfBairro, 1, 2);

        gridForm.add(new Label("Endereço:"), 0, 3);
        gridForm.add(tfEndereco, 1, 3);

        gridForm.add(new Label("Tipo de Resíduo"), 0, 4);
        gridForm.add(tfTipoResiduo, 1, 4);

        gridForm.add(new Label("Capacidade Máxima:"), 0, 5);
        gridForm.add(tfCapacidadeMaxima, 1, 5);

        gridForm.add(new Label ("Horário de Funcionamento:"), 0, 6);
        gridForm.add(tfHorarioFuncionamento, 1, 6);

        gridForm.add(new Label("Status:"), 0, 7);
        cbxStatus.getItems().addAll("Ativo", "Lotado");
        cbxStatus.setPromptText("Selecione...");
        gridForm.add(cbxStatus, 1, 7);

        HBox boxBotoes = new HBox(10);
        boxBotoes.setAlignment(Pos.CENTER);
        boxBotoes.getChildren().addAll(btnSalvar, btnPesquisar, btnLimpar, btnExcluir);

        VBox topBox = new VBox(10, gridForm, boxBotoes);
        panePrincipal.setTop(topBox);

        configurarTabela();
        configurarEventos();

        Scene scene = new Scene(panePrincipal, 750, 650);
        stage.setTitle("Gestão de Ecopontos");
        stage.setScene(scene);
        stage.show();

    }

    private void vincularCampos() {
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

        TableColumn<Ecoponto, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));

        TableColumn<Ecoponto, String> colBairro = new TableColumn<>("Bairro");
        colBairro.setCellValueFactory(new PropertyValueFactory<>("bairro"));

        TableColumn<Ecoponto, String> colEndereco = new TableColumn<>("Endereço");
        colEndereco.setCellValueFactory(new PropertyValueFactory<>("endereco"));

        TableColumn<Ecoponto, String> colTipo = new TableColumn<>("Resíduo");
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipoResiduo"));

        TableColumn<Ecoponto, Double> colCapacidade = new TableColumn<>("Capacidade");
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
        btnSalvar.setOnAction(e -> control.salvar());
        btnPesquisar.setOnAction(e -> control.pesquisarPorNome());
        btnLimpar.setOnAction(e -> control.limparCampos());
        btnExcluir.setOnAction(e -> {
            Ecoponto selecionado = table.getSelectionModel().getSelectedItem();
            control.excluir(selecionado);
        });
    }

    static void main(String[] args) {
        launch(args);
    }

}
