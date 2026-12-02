package indofx.admin.repository;

import indofx.admin.config.DatabaseConnection;
import indofx.admin.model.TransactionItem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi PostgreSQL untuk TransactionRepository (Menu 1 & Menu 6).
 * Memakai view public.v_transactions_monitoring.
 */
public class PostgresTransactionRepository extends AbstractPostgresRepository implements TransactionRepository {

    public PostgresTransactionRepository(DatabaseConnection db) {
        super(db);
    }

    private TransactionItem mapRow(ResultSet rs) throws SQLException {
        TransactionItem item = new TransactionItem();
        item.setId(rs.getInt("detail_id"));
        item.setTransactionId(rs.getInt("transaction_id"));
        item.setInvoiceNumber(rs.getString("invoice_number"));
        item.setStatus(rs.getString("status"));
        item.setCommissionRate(rs.getDouble("commission_rate"));
        item.setPaidAt(rs.getString("paid_at"));
        item.setCreatedAt(rs.getString("created_at"));
        item.setBuyerId(rs.getInt("buyer_id"));
        item.setBuyerName(rs.getString("buyer_name"));
        item.setBuyerEmail(rs.getString("buyer_email"));
        item.setAssetId(rs.getInt("asset_id"));
        item.setAssetTitle(rs.getString("asset_title"));
        item.setCreatorName(rs.getString("creator_name"));
        item.setGrossAmount(rs.getInt("gross_amount"));
        item.setCommissionAmount(rs.getInt("commission_amount"));
        item.setCreatorNetAmount(rs.getInt("creator_net_amount"));
        return item;
    }

    @Override
    public TransactionItem findById(int id) {
        String sql = "SELECT * FROM public.v_transactions_monitoring WHERE detail_id = ?";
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
    public List<TransactionItem> findAll() {
        return search("");
    }

    @Override
    public List<TransactionItem> search(String keyword) {
        List<TransactionItem> list = new ArrayList<>();
        String sql = "SELECT * FROM public.v_transactions_monitoring "
                   + "WHERE LOWER(invoice_number) LIKE LOWER(?) OR LOWER(buyer_name) LIKE LOWER(?) "
                   + "OR LOWER(buyer_email) LIKE LOWER(?) OR LOWER(asset_title) LIKE LOWER(?) "
                   + "ORDER BY created_at DESC, transaction_id DESC";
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
    public TransactionItem findByInvoice(String invoiceNumber) {
        String sql = "SELECT * FROM public.v_transactions_monitoring WHERE invoice_number = ? LIMIT 1";
        try {
            Connection conn = getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, invoiceNumber);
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
    public long getTotalGmv() {
        String sql = "SELECT COALESCE(SUM(gross_amount), 0) FROM public.v_transactions_monitoring WHERE status = 'LUNAS'";
        try {
            Connection conn = getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0L;
    }

    @Override
    public long getTotalCommission() {
        String sql = "SELECT COALESCE(SUM(commission_amount), 0) FROM public.v_transactions_monitoring WHERE status = 'LUNAS'";
        try {
            Connection conn = getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0L;
    }

    @Override
    public int countByStatus(String status) {
        String sql = "SELECT COUNT(*) FROM public.transactions WHERE UPPER(status) = UPPER(?)";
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
}
