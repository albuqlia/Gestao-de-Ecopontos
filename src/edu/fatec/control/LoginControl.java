package edu.fatec.control;

import edu.fatec.adapters.UsuarioDAO;
import edu.fatec.adapters.UsuarioDAOImpl;
import edu.fatec.model.Usuario;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class LoginControl {

    private StringProperty login = new SimpleStringProperty("");
    private StringProperty senha = new SimpleStringProperty("");

    private UsuarioDAO usuarioDAO = new UsuarioDAOImpl();
    private Usuario usuarioLogado;

    public StringProperty loginProperty() { return login; }
    public StringProperty senhaProperty() { return senha; }

    public Usuario getUsuarioLogado() { return usuarioLogado; }

    public boolean autenticar() throws Exception {
        if (login.get().trim().isEmpty() || senha.get().trim().isEmpty()) {
            throw new Exception("Preencha os campos de login e senha.");
        }

        usuarioLogado = usuarioDAO.autenticar(login.get(), senha.get());

        if (usuarioLogado == null) {
            throw new Exception("Usuário ou senha inválidos.");
        }

        return true;
    }
}

