package indofx.admin.repository;

import indofx.admin.config.DatabaseConnection;
import indofx.admin.model.Asset;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi PostgreSQL untuk AssetRepository (Menu 1 & Menu 2).
 */
public class PostgresAssetRepository extends AbstractPostgresRepository implements AssetRepository {

    public PostgresAssetRepository(DatabaseConnection db) {
        super(db);
    }

    private Asset mapRow(ResultSet rs) throws SQLException {
        Asset a = new Asset();
        a.setId(rs.getInt("id"));
        a.setTitle(rs.getString("title"));
        a.setSpecification(rs.getString("specification"));
        a.setPrice(rs.getInt("price"));
        a.setStatus(rs.getString("status"));
        a.setAdminNote(rs.getString("admin_note"));
        Object reviewerObj = rs.getObject("reviewed_by");
        if (reviewerObj != null) {
            a.setReviewedBy(((Number) reviewerObj).intValue());
        }
        a.setCreatedAt(rs.getString("created_at"));
        a.setCategoryId(rs.getInt("category_id"));
        a.setCategoryName(rs.getString("category_name"));
        a.setSellerId(rs.getInt("seller_id"));
        a.setCreatorName(rs.getString("creator_name"));
        a.setCreatorEmail(rs.getString("creator_email"));
        return a;
    }

    @Override
    public Asset findById(int id) {
        String sql = "SELECT * FROM public.v_assets_moderation WHERE id = ?";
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
    public List<Asset> findAll() {
        return search("", "Semua");
    }

    @Override
    public List<Asset> search(String keyword, String statusFilter) {
        List<Asset> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
                "SELECT * FROM public.v_assets_moderation "
                + "WHERE (LOWER(asset_code) LIKE LOWER(?) OR LOWER(title) LIKE LOWER(?) "
                + "OR LOWER(creator_name) LIKE LOWER(?) OR LOWER(category_name) LIKE LOWER(?))"
        );

        boolean hasStatus = statusFilter != null
                && !statusFilter.isEmpty()
                && !statusFilter.equalsIgnoreCase("Semua");
        if (hasStatus) {
            sql.append(" AND UPPER(status) = UPPER(?)");
        }
        sql.append(" ORDER BY CASE WHEN status = 'PENDING' THEN 0 ELSE 1 END, id ASC");

        try {
            Connection conn = getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
                String pattern = "%" + (keyword == null ? "" : keyword.trim()) + "%";
                ps.setString(1, pattern);
                ps.setString(2, pattern);
                ps.setString(3, pattern);
                ps.setString(4, pattern);
                if (hasStatus) {
                    ps.setString(5, statusFilter.trim());
                }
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
    public List<Asset> findRecentPending(int limit) {
        List<Asset> list = new ArrayList<>();
        String sql = "SELECT * FROM public.v_assets_moderation "
                   + "WHERE status = 'PENDING' ORDER BY created_at DESC, id DESC LIMIT ?";
        try {
            Connection conn = getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, Math.max(1, limit));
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
        String sql = "SELECT COUNT(*) FROM public.assets WHERE UPPER(status) = UPPER(?)";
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
    public boolean updateModerationStatus(int assetId, String status, String adminNote, Integer reviewerId) {
        String sql = "UPDATE public.assets "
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
                ps.setInt(4, assetId);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
