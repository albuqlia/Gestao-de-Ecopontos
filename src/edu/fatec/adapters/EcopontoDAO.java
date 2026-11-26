package edu.fatec.adapters;

import edu.fatec.model.Ecoponto;

import java.util.List;

public interface EcopontoDAO {

    void adicionar(Ecoponto ecoponto) throws Exception;
    void atualizar(Ecoponto ecoponto) throws Exception;
    void remover(long id) throws Exception;
    Ecoponto pesquisarPorId(long id) throws Exception;
    List<Ecoponto> listarTodos() throws Exception;
    List<Ecoponto> pesquisarPorNome(String nome) throws Exception;

}
