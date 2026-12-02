package indofx.admin.service;

/**
 * Implementasi standar perhitungan komisi berbasis persentase (contoh: 10% platform, 90% kreator).
 */
public class StandardCommissionPolicy implements CommissionPolicy {

    @Override
    public int calculateCommission(int grossAmount, double commissionPercent) {
        if (grossAmount <= 0 || commissionPercent <= 0) {
            return 0;
        }
        return (int) Math.round(grossAmount * (commissionPercent / 100.0));
    }

    @Override
    public int calculateCreatorNet(int grossAmount, double commissionPercent) {
        return Math.max(0, grossAmount - calculateCommission(grossAmount, commissionPercent));
    }
}
