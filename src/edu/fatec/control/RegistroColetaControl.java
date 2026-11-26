package edu.fatec.control;
import edu.fatec.model.Ecoponto;
import edu.fatec.model.RegistroColeta;
import edu.fatec.adapters.RegistroColetaDAO;
import edu.fatec.adapters.RegistroColetaDAOImpl;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDate;
import java.util.List;

public class RegistroColetaControl {

    private LongProperty id = new SimpleLongProperty(0);
    private StringProperty nomeMotorista = new SimpleStringProperty("");
    private StringProperty cpf = new SimpleStringProperty("");
    private StringProperty telefone = new SimpleStringProperty("");
    private StringProperty material = new SimpleStringProperty("");
    private DoubleProperty peso = new SimpleDoubleProperty(0.0);
    private ObjectProperty<LocalDate> dataColeta = new SimpleObjectProperty(LocalDate.now());
    private ObjectProperty<Ecoponto> ecoponto = new SimpleObjectProperty<>(new Ecoponto());
    private ObservableList<RegistroColeta> lista = FXCollections.observableArrayList();
    private RegistroColetaDAO registroColetaDAO = new RegistroColetaDAOImpl();

    public LongProperty idProperty() { return id; }
    public StringProperty nomeMotoristaProperty() { return nomeMotorista; }
    public StringProperty cpfProperty() { return cpf; }
    public StringProperty telefoneProperty() { return telefone; }
    public StringProperty materialProperty() { return material; }
    public DoubleProperty pesoProperty() { return peso; }
    public ObjectProperty<LocalDate> dataColetaProperty() { return dataColeta; }
    public ObjectProperty<Ecoponto> ecopontoObjectProperty() { return ecoponto; }

    public ObservableList<RegistroColeta> getLista(){
        return lista;
    }

    public RegistroColeta getEntity() {
        RegistroColeta r = new RegistroColeta();
        r.setId(id.get());
        r.setNomeMotorista(nomeMotorista.get());
        r.setCpf(cpf.get());
        r.setTelefone(telefone.get());
        r.setMaterial(material.get());
        r.setPeso(peso.get());
        r.setDataColeta(dataColeta.get());
        r.setEcoponto(ecoponto.get());
        return r;
    }

    public void setEntity(RegistroColeta r) {
        if (r != null) {
            id.set(r.getId());
            nomeMotorista.set(r.getNomeMotorista() == null ? "" : r.getNomeMotorista());
            cpf.set(r.getCpf() == null ? "" : r.getCpf());
            telefone.set(r.getTelefone() == null ? "" : r.getTelefone());
            material.set(r.getMaterial() == null ? "" : r.getMaterial());
            peso.set(r.getPeso());
            dataColeta.set(r.getDataColeta() == null ? LocalDate.now() : r.getDataColeta());
            ecoponto.set(r.getEcoponto() == null ? new Ecoponto() : r.getEcoponto());
        }
    }

    // Limpa o formulário preparando para um novo cadastro
    public void novo() {
        setEntity(new RegistroColeta());
    }

    // Grava um novo registro ou atualiza se já possuir ID
    public void salvar() throws Exception {
        RegistroColeta r = getEntity();
        if (r.getId() == 0) {
            registroColetaDAO.adicionar(r);
        } else {
            registroColetaDAO.atualizar(r);
        }
        novo();
        listarTodos();
    }

    // Pesquisa por motorista e atualiza a ObservableList da tabela
    public void pesquisar() throws Exception {
        lista.clear();
        List<RegistroColeta> encontrados = registroColetaDAO.pesquisarPorMotorista(nomeMotorista.get());
        lista.addAll(encontrados);
    }

    // Carrega todos os registros cadastrados no banco
    public void listarTodos() throws Exception {
        lista.clear();
        List<RegistroColeta> todos = registroColetaDAO.listarTodos();
        lista.addAll(todos);
    }

    // Exclui um registro pelo ID e atualiza a lista da tela
    public void remover(long id) throws Exception {
        registroColetaDAO.remover(id);
        listarTodos();
    }

    public Property<Ecoponto> ecopontoProperty() {
        return ecoponto;
    }
}


