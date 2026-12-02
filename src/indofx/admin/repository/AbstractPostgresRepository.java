package indofx.admin.repository;

import indofx.admin.config.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * Kelas induk abstrak untuk semua repository PostgreSQL.
 * Menerapkan Inheritance dan Dependency Inversion Principle (bergantung pada interface DatabaseConnection).
 */
public abstract class AbstractPostgresRepository {
    protected final DatabaseConnection db;

    protected AbstractPostgresRepository(DatabaseConnection db) {
        this.db = db;
    }

    protected Connection getConnection() throws SQLException {
        return db.getConnection();
    }
}
