package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {
    public static Connection getConnection() {
        try {
            Class.forName("org.h2.Driver");
            return DriverManager.getConnection("jdbc:h2:~/techmasterdb", "sa", "");
        } catch (Exception e) {
            throw new RuntimeException("Erro na conexão com o banco", e);
        }
    }
}
