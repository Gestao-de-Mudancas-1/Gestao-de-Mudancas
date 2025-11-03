package dao;

import java.sql.*;
import java.util.*;
import model.Mitigacao;

public class MitigacaoDAO {
    private Connection conn;

    public MitigacaoDAO() {
        conn = Conexao.getConnection();
    }

    public void inserir(Mitigacao m) {
        String sql = "INSERT INTO Mitigacao (riscoId, medida) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, m.getRiscoId());
            stmt.setString(2, m.getMedida());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Mitigacao> listarPorRisco(int riscoId) {
        List<Mitigacao> lista = new ArrayList<>();
        String sql = "SELECT * FROM Mitigacao WHERE riscoId = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, riscoId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Mitigacao m = new Mitigacao();
                m.setId(rs.getInt("id"));
                m.setRiscoId(rs.getInt("riscoId"));
                m.setMedida(rs.getString("medida"));
                lista.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
