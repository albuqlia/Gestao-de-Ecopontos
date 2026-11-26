package edu.fatec.adapters;

import edu.fatec.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAOImpl implements UsuarioDAO {
    @Override
    public Usuario autenticar(String login, String senha) throws Exception {
        String sql = "SELECT * FROM usuario WHERE login = ? AND senha = ? AND ativo = TRUE";
        Usuario u = null;

        try (Connection con = ResourceManager.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, login);
            stmt.setString(2, senha);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    u = new Usuario();
                    u.setId(rs.getLong("id_usuario"));
                    u.setLogin(rs.getString("login"));
                    u.setSenha(rs.getString("senha"));
                    u.setNomeUsuario(rs.getString("nome_usuario"));
                    u.setPerfil(rs.getString("perfil"));
                    u.setAtivo(rs.getBoolean("ativo"));
                }
            }
        }

        return u;
    }
}
