package indofx.admin.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DashboardSummary {
    private final int activeAssetsCount;
    private final int pendingAssetsCount;
    private final int totalUsersCount;
    private final long totalGmv;
    private final long totalCommission;
    private final List<Asset> recentPendingAssets;

    public DashboardSummary(int activeAssetsCount, int pendingAssetsCount, int totalUsersCount,
            long totalGmv, long totalCommission, List<Asset> recentPendingAssets) {
        this.activeAssetsCount = activeAssetsCount;
        this.pendingAssetsCount = pendingAssetsCount;
        this.totalUsersCount = totalUsersCount;
        this.totalGmv = totalGmv;
        this.totalCommission = totalCommission;
        this.recentPendingAssets = (recentPendingAssets == null)
                ? new ArrayList<>()
                : new ArrayList<>(recentPendingAssets);
    }

    public int getActiveAssetsCount() {
        return activeAssetsCount;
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