package util;
import java.sql.Connection;
import pos_app.util.DatabaseConnection;

public class TestConnect {
    public static void main(String[] args) {
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            System.out.println("✅ Kết nối thành công đến SQL Server!");
        } else {
            System.out.println("❌ Kết nối thất bại!");
        }
    }
}