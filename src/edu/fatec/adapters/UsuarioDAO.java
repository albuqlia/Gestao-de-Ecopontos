package edu.fatec.adapters;

import edu.fatec.model.Usuario;

public interface UsuarioDAO {

    Usuario autenticar(String login, String senha) throws Exception;

}
