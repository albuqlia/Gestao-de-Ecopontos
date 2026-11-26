package edu.fatec.adapters;

import edu.fatec.model.RegistroColeta;

import java.util.List;

public interface RegistroColetaDAO {

    void adicionar(RegistroColeta registro) throws Exception;
    void atualizar(RegistroColeta registro) throws Exception;
    void remover(long id) throws Exception;
    RegistroColeta pesquisarPorId(long id) throws Exception;
    List<RegistroColeta> pesquisarPorMotorista(String nomeMotorista) throws Exception;
    List<RegistroColeta> listarTodos() throws Exception;

}
