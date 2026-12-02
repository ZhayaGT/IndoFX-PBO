package indofx.admin.repository;

import indofx.admin.config.DatabaseConnection;
import indofx.admin.model.Report;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi PostgreSQL untuk ReportRepository (Menu 5: Persetujuan & Laporan Masalah).
 * Memakai view public.v_reports_detail dan tabel public.reports (trigger otomatis naikkan role Kreator).
 */
public class PostgresReportRepository extends AbstractPostgresRepository implements ReportRepository {

    public PostgresReportRepository(DatabaseConnection db) {
        super(db);
    }

    private Report mapRow(ResultSet rs) throws SQLException {
        Report r = new Report();
        r.setId(rs.getInt("id"));
        r.setReportType(rs.getString("report_type"));
        r.setSubject(rs.getString("subject"));
        r.setDescription(rs.getString("description"));
        r.setStatus(rs.getString("status"));
        r.setAdminNote(rs.getString("admin_note"));
        r.setCreatedAt(rs.getString("created_at"));
        r.setReporterId(rs.getInt("reporter_id"));
        r.setReporterDisplayName(rs.getString("reporter_display_name"));
        r.setReporterName(rs.getString("reporter_name"));
        r.setReporterRole(rs.getString("reporter_role"));
        r.setReporterEmail(rs.getString("reporter_email"));
        Object assetIdObj = rs.getObject("asset_id");
        if (assetIdObj != null) {
            r.setAssetId(((Number) assetIdObj).intValue());
        }
        r.setAssetTitle(rs.getString("asset_title"));
        return r;
    }

    @Override
    public Report findById(int id) {
        String sql = "SELECT * FROM public.v_reports_detail WHERE id = ?";
        try {
            Connection conn = getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return mapRow(rs);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Report> findAll() {
        return search("");
    }

    @Override
    public List<Report> search(String keyword) {
        List<Report> list = new ArrayList<>();
        String sql = "SELECT * FROM public.v_reports_detail "
                   + "WHERE LOWER(ticket_code) LIKE LOWER(?) OR LOWER(subject) LIKE LOWER(?) "
                   + "OR LOWER(reporter_display_name) LIKE LOWER(?) OR LOWER(reporter_email) LIKE LOWER(?) "
                   + "ORDER BY CASE WHEN status = 'DITINJAU' THEN 0 ELSE 1 END, id DESC";
        try {
            Connection conn = getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                String pattern = "%" + (keyword == null ? "" : keyword.trim()) + "%";
                ps.setString(1, pattern);
                ps.setString(2, pattern);
                ps.setString(3, pattern);
                ps.setString(4, pattern);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        list.add(mapRow(rs));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public int countByStatus(String status) {
        String sql = "SELECT COUNT(*) FROM public.reports WHERE UPPER(status) = UPPER(?)";
        try {
            Connection conn = getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, status);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public boolean updateStatus(int reportId, String status, String adminNote, Integer reviewerId) {
        String sql = "UPDATE public.reports "
                   + "SET status = ?, admin_note = ?, reviewed_by = ?, reviewed_at = CURRENT_TIMESTAMP "
                   + "WHERE id = ?";
        try {
            Connection conn = getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, status);
                if (adminNote == null || adminNote.trim().isEmpty()) {
                    ps.setNull(2, Types.VARCHAR);
                } else {
                    ps.setString(2, adminNote.trim());
                }
                if (reviewerId == null || reviewerId <= 0) {
                    ps.setNull(3, Types.BIGINT);
                } else {
                    ps.setInt(3, reviewerId);
                }
                ps.setInt(4, reportId);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
