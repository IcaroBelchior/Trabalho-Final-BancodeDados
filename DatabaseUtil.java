import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseUtil {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/projetobd"; // Altere para seu URL de banco de dados
    private static final String USERNAME = "Icaro"; // Altere para seu usuário de banco de dados
    private static final String PASSWORD = "12345"; // Altere para sua senha de banco de dados

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
    }
}
