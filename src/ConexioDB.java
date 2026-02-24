import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexioDB {
    // Ajusta usuario y contraseña según tu configuración local
    private static final String URL = "jdbc:mysql://localhost:3306/C2526_M0486_RA2?serverTimezone=UTC&useUnicode=true&characterEncoding=UTF-8";
    private static final String USER = "root";
    private static final String PASSWORD = "root"; 

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}