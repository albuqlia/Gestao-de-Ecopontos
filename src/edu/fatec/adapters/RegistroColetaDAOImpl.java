package edu.fatec.adapters;

import edu.fatec.model.Ecoponto;
import edu.fatec.model.RegistroColeta;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistroColetaDAOImpl implements RegistroColetaDAO {

    @Override
    public void adicionar(RegistroColeta registro) throws Exception {
        String sql = "INSERT INTO registro_coleta (nome_motorista, cpf, telefone, material, peso, data_coleta, ecoponto) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ResourceManager.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){;

            stmt.setString(1, registro.getNomeMotorista());
            stmt.setString(2, registro.getCpf());
            stmt.setString(3, registro.getTelefone());
            stmt.setString(4, registro.getMaterial());
            stmt.setDouble(5, registro.getPeso());
            stmt.setDate(6, Date.valueOf(registro.getDataColeta()));
            stmt.setLong(7, registro.getEcoponto().getId());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()){
                if (rs.next()) {
                    registro.setId(rs.getLong(1));
                }
            }
        }

    }

    @Override
    public void atualizar(RegistroColeta registro) throws Exception {
        String sql = "UPDATE registro_coleta SET nome_motorista = ?, cpf = ?, telefone = ?, " +
                "material = ?, peso = ?, data_coleta = ?, ecoponto = ? WHERE id_coleta = ?";

        try (Connection con = ResourceManager.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql)){

            stmt.setString(1, registro.getNomeMotorista());
            stmt.setString(2, registro.getCpf());
            stmt.setString(3, registro.getTelefone());
            stmt.setString(4, registro.getMaterial());
            stmt.setDouble(5, registro.getPeso());
            stmt.setDate(6, Date.valueOf(registro.getDataColeta()));
            stmt.setLong(7, registro.getEcoponto().getId());
            stmt.setLong(8, registro.getId());

            stmt.executeUpdate();
        }

    }

    @Override
    public void remover(long id) throws Exception {
        String sql = "DELETE FROM registro_coleta WHERE id_coleta = ?";

        try(Connection con = ResourceManager.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql)){

            stmt.setLong(1, id);
            stmt.executeUpdate();

        }

    }

    @Override
    public RegistroColeta pesquisarPorId(long id) throws Exception {
        RegistroColeta r = null;
        String sql = "SELECT rc.*, e.nome_ecoponto AS ecoponto_nome FROM registro_coleta rc " +
                "INNER JOIN ecoponto e ON e.id_ecoponto = rc.id_ecoponto " +
                "WHERE rc.id_coleta = ?";

        try (Connection con = ResourceManager.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql)){

            stmt.setLong(1, id);

            try(ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    r = extrairObjeto(rs);
                }
            }
        }

        return r;
    }

    @Override
    public List<RegistroColeta> pesquisarPorMotorista(String nomeMotorista) throws Exception {
        List<RegistroColeta> lista = new ArrayList<>();

        String sql = "SELECT rc.*, e.nome_ecoponto AS ecoponto_nome FROM registro_coleta rc " +
                "INNER JOIN ecoponto e ON e.id_ecoponto = rc.id_ecoponto " +
                "WHERE rc.nome_motorista LIKE ? ORDER BY rc.data_coleta DESC";

        try(Connection con = ResourceManager.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql)){

            stmt.setString(1, nomeMotorista);

            try(ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    lista.add(extrairObjeto(rs));
                }
            }
        }

        return lista;
    }

    @Override
    public List<RegistroColeta> listarTodos() throws Exception {
        List<RegistroColeta> lista = new ArrayList<>();

        String sql = "SELECT rc.*, e.nome_ecoponto FROM registro_coleta rc " +
                "INNER JOIN ecoponto e ON e.id_ecoponto = rc.id_ecoponto " +
                "ORDER BY rc.data_coleta DESC";

        try(Connection con = ResourceManager.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    lista.add(extrairObjeto(rs));
            }
        }

        return lista;
    }

    private RegistroColeta extrairObjeto(ResultSet rs) throws Exception{
        RegistroColeta r = new RegistroColeta();
        r.setId(rs.getLong("id_coleta"));
        r.setNomeMotorista(rs.getString("nome_motorista"));
        r.setCpf(rs.getString("cpf"));
        r.setTelefone(rs.getString("telefone"));
        r.setMaterial(rs.getString("material"));
        r.setPeso(rs.getDouble("peso"));
        Date dataSql = rs.getDate("data_coleta");
        if (dataSql != null) {
            r.setDataColeta(dataSql.toLocalDate());
        }

        Ecoponto e = new Ecoponto();
        e.setId(rs.getLong("id_ecoponto"));
        e.setNome(rs.getString("nome_ecoponto"));
        r.setEcoponto(e);

        return r;
    }
}
