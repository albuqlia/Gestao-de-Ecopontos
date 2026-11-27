package edu.fatec.adapters;

import edu.fatec.model.Ecoponto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.Alert;

public class EcopontoDAOImpl implements EcopontoDAO {
    @Override
    public void adicionar(Ecoponto ecoponto) throws Exception {
        String sql = "INSERT INTO ecoponto (nome_ecoponto, bairro, endereco, tipo_residuo, capacidade_maxima, horario_funcionamento, status, ativo) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ResourceManager.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, ecoponto.getNome());
            stmt.setString(2, ecoponto.getBairro());
            stmt.setString(3, ecoponto.getEndereco());
            stmt.setString(4, ecoponto.getTipoResiduo());
            stmt.setDouble(5, ecoponto.getCapacidadeMaxima());
            stmt.setString(6, ecoponto.getHorarioFuncionamento());
            stmt.setString(7, ecoponto.getStatus());
            stmt.setBoolean(8, true);

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    ecoponto.setId(rs.getLong(1));
                }
            }
        }

    }

    @Override
    public void atualizar(Ecoponto ecoponto) throws Exception {

        String sql = "UPDATE ecoponto SET nome_ecoponto = ?, bairro = ?, endereco = ?, tipo_residuo = ?, "
                + "capacidade_maxima = ?, horario_funcionamento = ?, status = ? "
                + "WHERE id_ecoponto = ?";

        try (Connection con = ResourceManager.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, ecoponto.getNome());
            stmt.setString(2, ecoponto.getBairro());
            stmt.setString(3, ecoponto.getEndereco());
            stmt.setString(4, ecoponto.getTipoResiduo());
            stmt.setDouble(5, ecoponto.getCapacidadeMaxima());
            stmt.setString(6, ecoponto.getHorarioFuncionamento());
            stmt.setString(7, ecoponto.getStatus());
            stmt.setLong(8, ecoponto.getId());

            stmt.executeUpdate();

        }

    }

    @Override
    public void remover(long id) throws Exception {

        String sql = "UPDATE ecoponto SET ativo = FALSE WHERE id_ecoponto = ?";

        try (Connection con = ResourceManager.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();

        }
    }

    @Override
    public Ecoponto pesquisarPorId(long id) throws Exception {

        String sql = "SELECT * FROM ecoponto WHERE id_ecoponto = ? AND ativo = TRUE";

        try (Connection con = ResourceManager.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return extrairObjeto(rs);
                }
            }

        }

        return null;

    }

    @Override
    public List<Ecoponto> listarTodos() throws Exception {

        List<Ecoponto> lista = new ArrayList<>();
        String sql = "SELECT * FROM ecoponto WHERE ativo = TRUE ORDER BY nome_ecoponto";

        try (Connection con = ResourceManager.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(extrairObjeto(rs));
            }
        }

        return lista;

    }

    @Override
    public List<Ecoponto> pesquisar(String termo) throws Exception {
        List<Ecoponto> lista = new ArrayList<>();
        String sql = "SELECT * FROM ecoponto WHERE nome_ecoponto LIKE ? OR bairro LIKE ?";

        try (Connection con = ResourceManager.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            String filtro = "%" + termo + "%";
            stmt.setString(1, filtro);
            stmt.setString(2, filtro);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Ecoponto e = new Ecoponto();
                    e.setId(rs.getLong("id_ecoponto"));
                    e.setNome(rs.getString("nome_ecoponto"));
                    e.setBairro(rs.getString("bairro"));
                    e.setEndereco(rs.getString("endereco"));
                    e.setTipoResiduo(rs.getString("tipo_residuo"));
                    e.setCapacidadeMaxima(rs.getDouble("capacidade_maxima"));
                    e.setHorarioFuncionamento(rs.getString("horario_funcionamento"));
                    e.setStatus(rs.getString("status"));
                    lista.add(e);
                }
            }
        }
        return lista;
    }

    private Ecoponto extrairObjeto(ResultSet rs) throws SQLException {

        Ecoponto e = new Ecoponto();
        e.setId(rs.getLong("id_ecoponto"));
        e.setNome(rs.getString("nome_ecoponto"));
        e.setBairro(rs.getString("bairro"));
        e.setEndereco(rs.getString("endereco"));
        e.setTipoResiduo(rs.getString("tipo_residuo"));
        e.setCapacidadeMaxima(rs.getDouble("capacidade_maxima"));
        e.setHorarioFuncionamento(rs.getString("horario_funcionamento"));
        e.setStatus(rs.getString("status"));
        return e;
    }
}