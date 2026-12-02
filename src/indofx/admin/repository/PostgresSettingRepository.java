package indofx.admin.repository;

import indofx.admin.config.DatabaseConnection;
import indofx.admin.model.PlatformSetting;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

/**
 * Implementasi PostgreSQL untuk SettingRepository (Menu 8: Pengaturan Sistem & Komisi).
 */
public class PostgresSettingRepository extends AbstractPostgresRepository implements SettingRepository {

    public PostgresSettingRepository(DatabaseConnection db) {
        super(db);
    }

    @Override
    public PlatformSetting getActiveSetting() {
        String sql = "SELECT commission_percent, min_payout_amount, payout_policy_note, updated_at "
                   + "FROM public.platform_settings WHERE id = 1";
        try {
            Connection conn = getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    PlatformSetting s = new PlatformSetting(
                            rs.getInt("commission_percent"),
                            rs.getInt("min_payout_amount"),
                            rs.getString("payout_policy_note")
                    );
                    s.setUpdatedAt(rs.getString("updated_at"));
                    return s;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return new PlatformSetting();
    }

    @Override
    public boolean saveSetting(PlatformSetting setting, Integer updatedBy) {
        String sql = "INSERT INTO public.platform_settings (id, commission_percent, min_payout_amount, payout_policy_note, updated_by, updated_at) "
                   + "VALUES (1, ?, ?, ?, ?, CURRENT_TIMESTAMP) "
                   + "ON CONFLICT (id) DO UPDATE SET "
                   + "commission_percent = EXCLUDED.commission_percent, "
                   + "min_payout_amount = EXCLUDED.min_payout_amount, "
                   + "payout_policy_note = EXCLUDED.payout_policy_note, "
                   + "updated_by = EXCLUDED.updated_by, "
                   + "updated_at = CURRENT_TIMESTAMP";
        try {
            Connection conn = getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, setting.getCommissionPercent());
                ps.setInt(2, setting.getMinPayoutAmount());
                ps.setString(3, setting.getPayoutPolicyNote());
                if (updatedBy == null || updatedBy <= 0) {
                    ps.setNull(4, Types.BIGINT);
                } else {
                    ps.setInt(4, updatedBy);
                }
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
