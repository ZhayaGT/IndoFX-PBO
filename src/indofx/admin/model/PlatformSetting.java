package indofx.admin.model;

/**
 * Model Entitas Pengaturan Sistem & Komisi Platform (Menu 8: Pengaturan Komisi).
 * Menunjukkan Enkapsulasi penuh dengan validasi pada setiap setter.
 */
public class PlatformSetting {
    private int commissionPercent;
    private int minPayoutAmount;
    private String payoutPolicyNote;
    private String updatedAt;

    public PlatformSetting() {
        this(10, 100000, "Pencairan dana diproses maksimal 1x24 jam kerja.");
    }

    public PlatformSetting(int commissionPercent, int minPayoutAmount, String payoutPolicyNote) {
        setCommissionPercent(commissionPercent);
        setMinPayoutAmount(minPayoutAmount);
        setPayoutPolicyNote(payoutPolicyNote);
    }

    public int getCreatorSharePercent() {
        return 100 - commissionPercent;
    }

    public int getCommissionPercent() {
        return commissionPercent;
    }

    public void setCommissionPercent(int commissionPercent) {
        if (commissionPercent < 0 || commissionPercent > 100) {
            throw new IllegalArgumentException("Persentase komisi harus antara 0 sampai 100.");
        }
        this.commissionPercent = commissionPercent;
    }

    public int getMinPayoutAmount() {
        return minPayoutAmount;
    }

    public void setMinPayoutAmount(int minPayoutAmount) {
        if (minPayoutAmount < 0) {
            throw new IllegalArgumentException("Minimum pencairan tidak boleh negatif.");
        }
        this.minPayoutAmount = minPayoutAmount;
    }

    public String getPayoutPolicyNote() {
        return payoutPolicyNote;
    }

    public void setPayoutPolicyNote(String payoutPolicyNote) {
        this.payoutPolicyNote = (payoutPolicyNote == null || payoutPolicyNote.trim().isEmpty())
                ? "Pencairan dana diproses maksimal 1x24 jam kerja."
                : payoutPolicyNote.trim();
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }
}
