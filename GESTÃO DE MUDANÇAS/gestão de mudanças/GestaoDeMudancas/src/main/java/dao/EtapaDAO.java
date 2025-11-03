package dao;

import java.sql.*;
import java.util.*;
import model.Etapa;

public class EtapaDAO {
    private Connection conn;

    public EtapaDAO() {
        conn = Conexao.getConnection();
    }

    public void inserir(Etapa e) {
        String sql = "INSERT INTO Etapa (mudancaId, descricao, dataPrevista, status) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, e.getMudancaId());
            stmt.setString(2, e.getDescricao());
            stmt.setDate(3, java.sql.Date.valueOf(e.getDataPrevista()));
            stmt.setString(4, e.getStatus());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public List<Etapa> listarPorMudanca(int mudancaId) {
        List<Etapa> lista = new ArrayList<>();
        String sql = "SELECT * FROM Etapa WHERE mudancaId = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, mudancaId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Etapa e = new Etapa();
                e.setId(rs.getInt("id"));
                e.setMudancaId(rs.getInt("mudancaId"));
                e.setDescricao(rs.getString("descricao"));
                e.setDataPrevista(rs.getDate("dataPrevista").toLocalDate());
                e.setStatus(rs.getString("status"));
                lista.add(e);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }
}
