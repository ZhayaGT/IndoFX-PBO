package indofx.admin.service;

import indofx.admin.model.Asset;
import indofx.admin.model.DashboardSummary;
import indofx.admin.repository.AssetRepository;
import indofx.admin.repository.TransactionRepository;
import indofx.admin.repository.UserRepository;
import java.util.List;

/**
 * Service untuk ringkasan KPI & antrean moderasi terbaru pada Menu 1 (Dashboard).
 * Menerapkan SRP dan Dependency Inversion Principle (bergantung pada interface repository).
 */
public class DashboardService {
    private final AssetRepository assetRepository;
    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;

    public DashboardService(AssetRepository assetRepository,
            UserRepository userRepository,
            TransactionRepository transactionRepository) {
        this.assetRepository = assetRepository;
        this.userRepository = userRepository;
        this.transactionRepository = transactionRepository;
    }

    public DashboardSummary loadSummary(int recentLimit) {
        int activeAssets = assetRepository.countByStatus("AKTIF");
        int pendingAssets = assetRepository.countByStatus("PENDING");
        int totalUsers = userRepository.findAll().size();
        long totalGmv = transactionRepository.getTotalGmv();
        long totalCommission = transactionRepository.getTotalCommission();
        List<Asset> recentPending = assetRepository.findRecentPending(recentLimit);
        return new DashboardSummary(activeAssets, pendingAssets, totalUsers, totalGmv, totalCommission, recentPending);
    }
}
