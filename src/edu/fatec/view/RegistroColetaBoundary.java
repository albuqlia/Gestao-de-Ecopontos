package edu.fatec.view;
import edu.fatec.adapters.EcopontoDAO;
import edu.fatec.adapters.EcopontoDAOImpl;
import edu.fatec.control.RegistroColetaControl;
import edu.fatec.model.Ecoponto;
import edu.fatec.model.RegistroColeta;
import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.util.Callback;
import javafx.util.converter.NumberStringConverter;

import java.time.LocalDate;
import java.util.List;

public class RegistroColetaBoundary extends Application {

    private TextField tfId = new TextField();
    private TextField tfNomeMotorista = new TextField();
    private TextField tfCpf = new TextField();
    private TextField tfTelefone = new TextField();
    private TextField tfMaterial = new TextField();
    private TextField tfPeso = new TextField();
    private DatePicker tfDataColeta = new DatePicker(LocalDate.now());
    private ComboBox<Ecoponto> cmbEcoponto = new ComboBox<>();

    private Button btnSalvar = new Button("Salvar");
    private Button btnPesquisar = new Button("Pesquisar por Motorista");
    private Button btnNovo = new Button("Novo / Limpar");

    private TableView<RegistroColeta> table = new TableView<>();

    private RegistroColetaControl control = new RegistroColetaControl();

    @Override
    public void start(Stage stage) throws Exception {
        BorderPane mainPane = new BorderPane();
        mainPane.setStyle("-fx-padding: 15px;");

        tfId.setEditable(false);

        carregarEcopontos();

        gerarBindings();

        configurarTabela();

        mainPane.setTop(criarFormulario());
        mainPane.setCenter(table);

        btnSalvar.setOnAction(e -> {
            try {
                control.salvar();
                mostrarAlerta(Alert.AlertType.INFORMATION, "Sucesso", "Registro salvo com sucesso!");
            } catch (Exception ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Erro ao Salvar", ex.getMessage());
            }
        });

        btnPesquisar.setOnAction(e -> {
            try {
                control.pesquisar();
            } catch (Exception ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Erro ao Pesquisar", ex.getMessage());
            }
        });

        btnNovo.setOnAction(e -> control.novo());

        table.getSelectionModel().selectedItemProperty().addListener((obs, antigo, selecionado) -> {
            if (selecionado != null) {
                control.setEntity(selecionado);
            }
        });

        try {
            control.listarTodos();
        } catch (Exception ex) {
            System.err.println("Erro ao carregar lista inicial: " + ex.getMessage());
        }

        Scene scene = new Scene(mainPane, 900, 600);
        stage.setTitle("Gestão de Registros de Coleta - Ecoponto");
        stage.setScene(scene);
        stage.show();
    }

    private void gerarBindings() {
        Bindings.bindBidirectional(tfId.textProperty(), control.idProperty(), new NumberStringConverter());
        tfNomeMotorista.textProperty().bindBidirectional(control.nomeMotoristaProperty());
        tfCpf.textProperty().bindBidirectional(control.cpfProperty());
        tfTelefone.textProperty().bindBidirectional(control.telefoneProperty());
        tfMaterial.textProperty().bindBidirectional(control.materialProperty());
        Bindings.bindBidirectional(tfPeso.textProperty(), control.pesoProperty(), new NumberStringConverter());
        tfDataColeta.valueProperty().bindBidirectional(control.dataColetaProperty());
        cmbEcoponto.valueProperty().bindBidirectional(control.ecopontoProperty());
    }

    private void carregarEcopontos() {
        try {
            EcopontoDAO ecopontoDAO = new EcopontoDAOImpl();
            List<Ecoponto> listaEcopontos = ecopontoDAO.listarTodos();
            cmbEcoponto.getItems().addAll(listaEcopontos);
        } catch (Exception e) {
            System.err.println("Erro ao carregar Ecopontos no ComboBox: " + e.getMessage());
        }
    }

    private GridPane criarFormulario() {
        GridPane gridForm = new GridPane();
        gridForm.setHgap(10);
        gridForm.setVgap(8);
        gridForm.setStyle("-fx-padding: 0 0 15 0;");

        gridForm.add(new Label("ID:"), 0, 0);
        gridForm.add(tfId, 1, 0);

        gridForm.add(new Label("Motorista:"), 0, 1);
        gridForm.add(tfNomeMotorista, 1, 1);

        gridForm.add(new Label("CPF:"), 0, 2);
        gridForm.add(tfCpf, 1, 2);

        gridForm.add(new Label("Telefone:"), 0, 3);
        gridForm.add(tfTelefone, 1, 3);

        gridForm.add(new Label("Material:"), 2, 0);
        gridForm.add(tfMaterial, 3, 0);

        gridForm.add(new Label("Peso (kg):"), 2, 1);
        gridForm.add(tfPeso, 3, 1);

        gridForm.add(new Label("Data Coleta:"), 2, 2);
        gridForm.add(tfDataColeta, 3, 2);

        gridForm.add(new Label("Ecoponto Origem:"), 2, 3);
        gridForm.add(cmbEcoponto, 3, 3);

        HBox boxBotoes = new HBox(10, btnSalvar, btnPesquisar, btnNovo);
        gridForm.add(boxBotoes, 1, 4, 3, 1);

        return gridForm;
    }

    @SuppressWarnings("unchecked")
    private void configurarTabela() {
        TableColumn<RegistroColeta, Long> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<RegistroColeta, String> colMotorista = new TableColumn<>("Motorista");
        colMotorista.setCellValueFactory(new PropertyValueFactory<>("nomeMotorista"));

        TableColumn<RegistroColeta, String> colCpf = new TableColumn<>("CPF");
        colCpf.setCellValueFactory(new PropertyValueFactory<>("cpf"));

        TableColumn<RegistroColeta, String> colMaterial = new TableColumn<>("Material");
        colMaterial.setCellValueFactory(new PropertyValueFactory<>("material"));

        TableColumn<RegistroColeta, Double> colPeso = new TableColumn<>("Peso (kg)");
        colPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));

        TableColumn<RegistroColeta, LocalDate> colData = new TableColumn<>("Data");
        colData.setCellValueFactory(new PropertyValueFactory<>("dataColeta"));

        TableColumn<RegistroColeta, String> colEcoponto = new TableColumn<>("Ecoponto");
        colEcoponto.setCellValueFactory(itemData ->
                new ReadOnlyStringWrapper(
                        itemData.getValue().getEcoponto() != null ? itemData.getValue().getEcoponto().getNome() : ""
                )
        );

        TableColumn<RegistroColeta, Void> colAcoes = new TableColumn<>("Ações");
        Callback<TableColumn<RegistroColeta, Void>, TableCell<RegistroColeta, Void>> cellFactory =
                param -> new TableCell<>() {
                    private final Button btnExcluir = new Button("Excluir");

                    {
                        btnExcluir.setStyle("-fx-background-color: #ff4d4d; -fx-text-fill: white;");
                        btnExcluir.setOnAction(event -> {
                            RegistroColeta registro = getTableView().getItems().get(getIndex());
                            if (registro != null) {
                                try {
                                    control.remover(registro.getId());
                                    mostrarAlerta(Alert.AlertType.INFORMATION, "Exclusão", "Registro removido com sucesso!");
                                } catch (Exception ex) {
                                    mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível excluir: " + ex.getMessage());
                                }
                            }
                        });
                    }

                    @Override
                    protected void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            setGraphic(btnExcluir);
                        }
                    }
                };
        colAcoes.setCellFactory(cellFactory);

        table.getColumns().addAll(colId, colMotorista, colCpf, colMaterial, colPeso, colData, colEcoponto, colAcoes);
        table.setItems(control.getLista());
    }

    // Auxiliar para exibir diálogos na tela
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
