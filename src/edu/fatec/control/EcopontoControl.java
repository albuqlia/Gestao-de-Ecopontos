package edu.fatec.control;

import edu.fatec.model.Ecoponto;
import edu.fatec.adapters.EcopontoDAO;
import edu.fatec.adapters.EcopontoDAOImpl;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.List;

public class EcopontoControl {

    private LongProperty id = new SimpleLongProperty(0);
    private StringProperty nome = new SimpleStringProperty("");
    private StringProperty bairro = new SimpleStringProperty("");
    private StringProperty endereco = new SimpleStringProperty("");
    private StringProperty tipoResiduo = new SimpleStringProperty("");
    private DoubleProperty capacidadeMaxima = new SimpleDoubleProperty(0.0);
    private StringProperty horarioFuncionamento = new SimpleStringProperty("");
    private StringProperty status = new SimpleStringProperty("");
    private StringProperty termoBusca = new SimpleStringProperty("");
    private ObservableList<Ecoponto> lista = FXCollections.observableArrayList();
    private EcopontoDAO ecopontoDAO;

    public EcopontoControl() {
        try {
            this.ecopontoDAO = new EcopontoDAOImpl();
            carregarTodos();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Ecoponto getEntity() {

        Ecoponto e = new Ecoponto();
        e.setId(this.id.get());
        e.setNome(this.nome.get());
        e.setBairro(this.bairro.get());
        e.setEndereco(this.endereco.get());
        e.setTipoResiduo(this.tipoResiduo.get());
        e.setCapacidadeMaxima(this.capacidadeMaxima.get());
        e.setHorarioFuncionamento(this.horarioFuncionamento.get());
        e.setStatus(this.status.get());
        return e;

    }

    public void setEntity(Ecoponto e) {

        if (e != null) {
            this.id.set(e.getId());
            this.nome.set(e.getNome());
            this.bairro.set(e.getBairro());
            this.endereco.set(e.getEndereco());
            this.tipoResiduo.set(e.getTipoResiduo());
            this.capacidadeMaxima.set(e.getCapacidadeMaxima());
            this.horarioFuncionamento.set(e.getHorarioFuncionamento());
            this.status.set(e.getStatus());

        }

    }

    public void limparCampos() {

        setEntity(new Ecoponto());

    }

    public void salvar() {
        try {
            Ecoponto e = getEntity();
            if (e.getId() == 0) {
                ecopontoDAO.adicionar(e);
            } else {
                ecopontoDAO.atualizar(e);
            }
            limparCampos();
            carregarTodos();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void pesquisar() throws Exception {
        lista.clear();
        if (termoBusca.get() == null || termoBusca.get().trim().isEmpty()) {
            lista.addAll(ecopontoDAO.listarTodos());
        } else {
            lista.addAll(ecopontoDAO.pesquisar(termoBusca.get()));
        }
    }


    public void carregarTodos() {
        try {
            lista.clear();
            List<Ecoponto> resultado = ecopontoDAO.listarTodos();
            lista.addAll(resultado);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void excluir(Ecoponto e) {
        try {
            if (e != null) {
                ecopontoDAO.remover(e.getId());
                carregarTodos();
                limparCampos();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public LongProperty idProperty() { return id; }
    public StringProperty nomeProperty() { return nome; }
    public StringProperty bairroProperty() { return bairro; }
    public StringProperty enderecoProperty() { return endereco; }
    public StringProperty tipoResiduoProperty() { return tipoResiduo; }
    public DoubleProperty capacidadeMaximaProperty() { return capacidadeMaxima; }
    public StringProperty horarioFuncionamentoProperty() { return horarioFuncionamento; }
    public StringProperty statusProperty() { return status; }
    public ObservableList<Ecoponto> getLista() { return lista; }
    public StringProperty termoBuscaProperty() { return termoBusca; }

}
