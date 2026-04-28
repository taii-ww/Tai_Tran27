package Connection;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Lớp quản lý kết nối SQL Server duy nhất (Singleton Pattern)
 */
public class DatabaseConnection {

    private static final String URL      = "jdbc:sqlserver://localhost:1433;databaseName=jobportal2;encrypt=false;trustServerCertificate=true";
    private static final String USERNAME = "sa";
    private static final String PASSWORD = "tai1222006";

    private static DatabaseConnection instance;
    private Connection connection;

    private DatabaseConnection() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            this.connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("✅ Kết nối SQL Server thành công!");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Không tìm thấy JDBC Driver: " + e.getMessage());
            throw new RuntimeException("JDBC Driver không tồn tại", e);
        } catch (SQLException e) {
            System.err.println("❌ Lỗi kết nối SQL Server: " + e.getMessage());
            throw new RuntimeException("Không thể kết nối database", e);
        }
    }

    /** Lấy instance duy nhất (Singleton) */
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null || isConnectionClosed()) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    private static boolean isConnectionClosed() {
        try {
            return instance.connection == null || instance.connection.isClosed();
        } catch (SQLException e) {
            return true;
        }
    }

    /** Trả về Connection để dùng trong DAO */
    public Connection getConnection() {
        return connection;
    }

    /** Đóng kết nối khi thoát ứng dụng */
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("🔌 Đã đóng kết nối database.");
            }
        } catch (SQLException e) {
            System.err.println("Lỗi đóng kết nối: " + e.getMessage());
        }
    }
}