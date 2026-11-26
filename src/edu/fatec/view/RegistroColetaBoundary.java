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

    // 1. Componentes do Formulário (UI Controls)
    private TextField txtId = new TextField();
    private TextField txtNomeMotorista = new TextField();
    private TextField txtCpf = new TextField();
    private TextField txtTelefone = new TextField();
    private TextField txtMaterial = new TextField();
    private TextField txtPeso = new TextField();
    private DatePicker txtDataColeta = new DatePicker(LocalDate.now());
    private ComboBox<Ecoponto> cmbEcoponto = new ComboBox<>();

    // 2. Botões de Ação
    private Button btnSalvar = new Button("Salvar");
    private Button btnPesquisar = new Button("Pesquisar por Motorista");
    private Button btnNovo = new Button("Novo / Limpar");

    // 3. Tabela de Registros
    private TableView<RegistroColeta> table = new TableView<>();

    // 4. Instância da camada Control
    private RegistroColetaControl control = new RegistroColetaControl();

    @Override
    public void start(Stage stage) throws Exception {
        BorderPane mainPane = new BorderPane();
        mainPane.setStyle("-fx-padding: 15px;");

        // Trava o campo ID para edição manual (gerado automaticamente)
        txtId.setEditable(false);

        // Carrega a lista de Ecopontos no ComboBox
        carregarEcopontos();

        // Faz os Bindings entre os campos e as propriedades reativas do Control
        gerarBindings();

        // Configura as colunas da TableView
        configurarTabela();

        // Monta os painéis na tela
        mainPane.setTop(criarFormulario());
        mainPane.setCenter(table);

        // Ações dos Botões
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

        // Evento de seleção da linha da tabela (popular os campos ao clicar)
        table.getSelectionModel().selectedItemProperty().addListener((obs, antigo, selecionado) -> {
            if (selecionado != null) {
                control.setEntity(selecionado);
            }
        });

        // Carrega todos os registros cadastrados ao iniciar a tela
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

    // Vincula os controles visuais com o RegistroColetaControl
    private void gerarBindings() {
        Bindings.bindBidirectional(txtId.textProperty(), control.idProperty(), new NumberStringConverter());
        txtNomeMotorista.textProperty().bindBidirectional(control.nomeMotoristaProperty());
        txtCpf.textProperty().bindBidirectional(control.cpfProperty());
        txtTelefone.textProperty().bindBidirectional(control.telefoneProperty());
        txtMaterial.textProperty().bindBidirectional(control.materialProperty());
        Bindings.bindBidirectional(txtPeso.textProperty(), control.pesoProperty(), new NumberStringConverter());
        txtDataColeta.valueProperty().bindBidirectional(control.dataColetaProperty());
        cmbEcoponto.valueProperty().bindBidirectional(control.ecopontoProperty());
    }

    // Carrega os ecopontos do banco de dados para preencher a seleção
    private void carregarEcopontos() {
        try {
            EcopontoDAO ecopontoDAO = new EcopontoDAOImpl();
            List<Ecoponto> listaEcopontos = ecopontoDAO.listarTodos();
            cmbEcoponto.getItems().addAll(listaEcopontos);
        } catch (Exception e) {
            System.err.println("Erro ao carregar Ecopontos no ComboBox: " + e.getMessage());
        }
    }

    // Constrói o layout do formulário usando GridPane
    private GridPane criarFormulario() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(8);
        grid.setStyle("-fx-padding: 0 0 15 0;");

        grid.add(new Label("ID:"), 0, 0);
        grid.add(txtId, 1, 0);

        grid.add(new Label("Motorista:"), 0, 1);
        grid.add(txtNomeMotorista, 1, 1);

        grid.add(new Label("CPF:"), 0, 2);
        grid.add(txtCpf, 1, 2);

        grid.add(new Label("Telefone:"), 0, 3);
        grid.add(txtTelefone, 1, 3);

        grid.add(new Label("Material:"), 2, 0);
        grid.add(txtMaterial, 3, 0);

        grid.add(new Label("Peso (kg):"), 2, 1);
        grid.add(txtPeso, 3, 1);

        grid.add(new Label("Data Coleta:"), 2, 2);
        grid.add(txtDataColeta, 3, 2);

        grid.add(new Label("Ecoponto Origem:"), 2, 3);
        grid.add(cmbEcoponto, 3, 3);

        HBox boxBotoes = new HBox(10, btnSalvar, btnPesquisar, btnNovo);
        grid.add(boxBotoes, 1, 4, 3, 1);

        return grid;
    }

    // Configura o mapeamento das colunas da TableView e a coluna de exclusão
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

        // Mapeia o nome do Ecoponto associado
        TableColumn<RegistroColeta, String> colEcoponto = new TableColumn<>("Ecoponto");
        colEcoponto.setCellValueFactory(itemData ->
                new ReadOnlyStringWrapper(
                        itemData.getValue().getEcoponto() != null ? itemData.getValue().getEcoponto().getNome() : ""
                )
        );

        // Coluna com o botão "Excluir" por linha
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