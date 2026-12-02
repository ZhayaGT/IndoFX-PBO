package indofx.admin.service;

import indofx.admin.model.Asset;
import indofx.admin.repository.AssetRepository;
import java.util.List;

/**
 * Service untuk moderasi & persetujuan aset (Menu 1 & Menu 2).
 */
public class AssetModerationService {
    private final AssetRepository assetRepository;

    public AssetModerationService(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    public List<Asset> listAssets(String keyword, String statusFilter) {
        return assetRepository.search(keyword, statusFilter);
    }

    public Asset getById(int assetId) {
        return assetRepository.findById(assetId);
    }

    public int countPending() {
        return assetRepository.countByStatus("PENDING");
    }

    public boolean approveAsset(int assetId, String adminNote, Integer reviewerId) {
        return assetRepository.updateModerationStatus(assetId, "AKTIF", adminNote, reviewerId);
    }

    public boolean rejectAsset(int assetId, String adminNote, Integer reviewerId) {
        return assetRepository.updateModerationStatus(assetId, "DITOLAK", adminNote, reviewerId);
    }
}
