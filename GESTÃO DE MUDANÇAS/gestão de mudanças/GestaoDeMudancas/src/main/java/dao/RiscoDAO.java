package dao;

import java.sql.*;
import java.util.*;
import model.Risco;

public class RiscoDAO {
    private Connection conn;

    public RiscoDAO() {
        conn = Conexao.getConnection();
    }

    public void inserir(Risco r) {
        String sql = "INSERT INTO Risco (mudancaId, descricao) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, r.getMudancaId());
            stmt.setString(2, r.getDescricao());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Risco> listarPorMudanca(int mudancaId) {
        List<Risco> lista = new ArrayList<>();
        String sql = "SELECT * FROM Risco WHERE mudancaId = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, mudancaId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Risco r = new Risco();
                r.setId(rs.getInt("id"));
                r.setMudancaId(rs.getInt("mudancaId"));
                r.setDescricao(rs.getString("descricao"));
                lista.add(r);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
