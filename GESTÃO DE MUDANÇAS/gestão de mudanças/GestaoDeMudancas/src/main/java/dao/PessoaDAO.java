package dao;

import java.sql.*;
import java.util.*;
import model.Pessoa;

public class PessoaDAO {
    private Connection conn;

    public PessoaDAO() {
        conn = Conexao.getConnection();
    }

    public void inserir(Pessoa p) {
        String sql = "INSERT INTO Pessoa (nome, cargo, email) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCargo());
            stmt.setString(3, p.getEmail());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Pessoa> listarTodas() {
        List<Pessoa> lista = new ArrayList<>();
        String sql = "SELECT * FROM Pessoa";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Pessoa p = new Pessoa();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setCargo(rs.getString("cargo"));
                p.setEmail(rs.getString("email"));
                lista.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
