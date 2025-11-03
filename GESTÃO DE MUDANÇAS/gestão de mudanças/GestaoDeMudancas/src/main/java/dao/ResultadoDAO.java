package dao;

import java.sql.*;
import java.util.*;
import model.Resultado;

public class ResultadoDAO {
    private Connection conn;

    public ResultadoDAO() {
        conn = Conexao.getConnection();
    }

    public void inserir(Resultado r) {
        String sql = "INSERT INTO Resultado (mudancaId, sucesso, falhas, efeitosColaterais, recomendacoes) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, r.getMudancaId());
            stmt.setBoolean(2, r.isSucesso());
            stmt.setString(3, r.getFalhas());
            stmt.setString(4, r.getEfeitosColaterais());
            stmt.setString(5, r.getRecomendacoes());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Resultado buscarPorMudanca(int mudancaId) {
        String sql = "SELECT * FROM Resultado WHERE mudancaId = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, mudancaId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Resultado r = new Resultado();
                r.setId(rs.getInt("id"));
                r.setMudancaId(rs.getInt("mudancaId"));
                r.setSucesso(rs.getBoolean("sucesso"));
                r.setFalhas(rs.getString("falhas"));
                r.setEfeitosColaterais(rs.getString("efeitosColaterais"));
                r.setRecomendacoes(rs.getString("recomendacoes"));
                return r;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
