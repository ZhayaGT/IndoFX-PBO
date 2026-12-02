package indofx.admin.repository;

import indofx.admin.config.DatabaseConnection;
import indofx.admin.model.Payout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi PostgreSQL untuk PayoutRepository (Menu 7: Verifikasi Pencairan Dana).
 */
public class PostgresPayoutRepository extends AbstractPostgresRepository implements PayoutRepository {

    public PostgresPayoutRepository(DatabaseConnection db) {
        super(db);
    }

    private Payout mapRow(ResultSet rs) throws SQLException {
        Payout p = new Payout();
        p.setId(rs.getInt("id"));
        p.setSellerId(rs.getInt("seller_id"));
        p.setCreatorName(rs.getString("creator_name"));
        p.setBankName(rs.getString("bank_name"));
        p.setAccountNumber(rs.getString("account_number"));
        p.setAccountHolder(rs.getString("account_holder"));
        p.setAmount(rs.getInt("amount"));
        p.setStatus(rs.getString("status"));
        p.setTransferReference(rs.getString("transfer_reference"));
        p.setCreatedAt(rs.getString("created_at"));
        return p;
    }

    @Override
    public Payout findById(int id) {
        String sql = "SELECT * FROM public.v_payouts_list WHERE id = ?";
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
    public List<Payout> findAll() {
        return search("", "Semua");
    }

    @Override
    public List<Payout> search(String keyword, String statusFilter) {
        List<Payout> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
                "SELECT * FROM public.v_payouts_list "
                + "WHERE (LOWER(payout_code) LIKE LOWER(?) OR LOWER(creator_name) LIKE LOWER(?) "
                + "OR LOWER(bank_name) LIKE LOWER(?) OR LOWER(account_number) LIKE LOWER(?))"
        );

        boolean hasStatus = statusFilter != null
                && !statusFilter.isEmpty()
                && !statusFilter.equalsIgnoreCase("Semua");
        if (hasStatus) {
            sql.append(" AND UPPER(status) = UPPER(?)");
        }
        sql.append(" ORDER BY CASE WHEN status = 'PENDING' THEN 0 ELSE 1 END, id DESC");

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
    public int countByStatus(String status) {
        String sql = "SELECT COUNT(*) FROM public.payouts WHERE UPPER(status) = UPPER(?)";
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
    public boolean updateVerificationStatus(int payoutId, String status, String transferReference, Integer reviewerId) {
        String sql = "UPDATE public.payouts "
                   + "SET status = ?, transfer_reference = ?, reviewed_by = ?, reviewed_at = CURRENT_TIMESTAMP "
                   + "WHERE id = ?";
        try {
            Connection conn = getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, status);
                if (transferReference == null || transferReference.trim().isEmpty()) {
                    ps.setNull(2, Types.VARCHAR);
                } else {
                    ps.setString(2, transferReference.trim());
                }
                if (reviewerId == null || reviewerId <= 0) {
                    ps.setNull(3, Types.BIGINT);
                } else {
                    ps.setInt(3, reviewerId);
                }
                ps.setInt(4, payoutId);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
