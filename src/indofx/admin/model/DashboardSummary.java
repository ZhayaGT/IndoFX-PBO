package indofx.admin.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Model Ringkasan KPI Dashboard (Menu 1: Ringkasan Dashboard).
 * Menerapkan Relasi Kelas (Agregasi) dengan menampung List&lt;Asset&gt; antrean moderasi terbaru.
 */
public class DashboardSummary {
    private final int pendingAssetsCount;
    private final int totalUsersCount;
    private final long totalGmv;
    private final long totalCommission;
    private final List<Asset> recentPendingAssets;

    public DashboardSummary(int pendingAssetsCount, int totalUsersCount,
            long totalGmv, long totalCommission, List<Asset> recentPendingAssets) {
        this.pendingAssetsCount = pendingAssetsCount;
        this.totalUsersCount = totalUsersCount;
        this.totalGmv = totalGmv;
        this.totalCommission = totalCommission;
        this.recentPendingAssets = (recentPendingAssets == null)
                ? new ArrayList<>()
                : new ArrayList<>(recentPendingAssets);
    }

    public int getPendingAssetsCount() {
        return pendingAssetsCount;
    }

    public int getTotalUsersCount() {
        return totalUsersCount;
    }

    public long getTotalGmv() {
        return totalGmv;
    }

    public long getTotalCommission() {
        return totalCommission;
    }

    public List<Asset> getRecentPendingAssets() {
        return Collections.unmodifiableList(recentPendingAssets);
    }
}
