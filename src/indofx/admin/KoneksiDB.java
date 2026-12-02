package indofx.admin;

import indofx.admin.config.ServiceFactory;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * Helper kompatibilitas koneksi database agar seluruh pemanggil KoneksiDB
 * memakai koneksi PostgreSQL yang sama (db_indofx_desktop_model via ServiceFactory).
 */
public class KoneksiDB {
    public static Connection getConnection() throws SQLException {
        return ServiceFactory.getDatabaseConnection().getConnection();
    }
}