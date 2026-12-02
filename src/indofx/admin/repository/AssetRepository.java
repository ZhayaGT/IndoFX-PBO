package indofx.admin.repository;

import indofx.admin.model.Asset;
import java.util.List;

/**
 * Kontrak repository untuk moderasi & daftar aset (Menu 1 & Menu 2).
 * Mewarisi ReadRepository (ISP: tidak dipaksa menyediakan delete).
 */
public interface AssetRepository extends ReadRepository<Asset> {
    List<Asset> search(String keyword, String statusFilter);
    List<Asset> findRecentPending(int limit);
    int countByStatus(String status);
    boolean updateModerationStatus(int assetId, String status, String adminNote, Integer reviewerId);
}
