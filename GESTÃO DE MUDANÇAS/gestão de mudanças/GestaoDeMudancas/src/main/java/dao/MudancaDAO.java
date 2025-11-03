package dao;

import java.sql.*;
import java.util.*;
import model.Mudanca;

public class MudancaDAO {
    private Connection conn;

    public MudancaDAO() {
        conn = Conexao.getConnection();
    }

    public void inserir(Mudanca m) {
        String sql = "INSERT INTO Mudanca (descricao, justificativa, tipo, impacto, urgencia, dataSolicitacao) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, m.getDescricao());
            stmt.setString(2, m.getJustificativa());
            stmt.setString(3, m.getTipo());
            stmt.setString(4, m.getImpacto());
            stmt.setString(5, m.getUrgencia());
            stmt.setDate(6, java.sql.Date.valueOf(m.getDataSolicitacao()));
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Mudanca> listarTodas() {
        List<Mudanca> lista = new ArrayList<>();
        String sql = "SELECT * FROM Mudanca";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Mudanca m = new Mudanca();
                m.setId(rs.getInt("id"));
                m.setDescricao(rs.getString("descricao"));
                m.setJustificativa(rs.getString("justificativa"));
                m.setTipo(rs.getString("tipo"));
                m.setImpacto(rs.getString("impacto"));
                m.setUrgencia(rs.getString("urgencia"));
                m.setDataSolicitacao(rs.getDate("dataSolicitacao").toLocalDate());
                lista.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
