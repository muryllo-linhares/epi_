package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    private static final String URL = 
        "jdbc:mysql://localhost:3306/bd_estq?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private static Connection connection = null;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Conexão estabelecida com sucesso!");
            } catch (ClassNotFoundException e) {
                System.out.println("Driver do MySQL não encontrado");
                System.out.println(e.getMessage());
                e.printStackTrace();
                throw new SQLException("Driver não encontrado", e);
            } catch (SQLException e) {
                System.out.println("Erro ao conectar ao banco de dados");
                System.out.println(e.getMessage());
                e.printStackTrace();
                throw e;
            }
        }
        return connection;
    }

    public static void disconnect() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Conexão encerrada com sucesso!");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao fechar a conexão: " + e.getMessage());
            e.printStackTrace();
        }
    }
}