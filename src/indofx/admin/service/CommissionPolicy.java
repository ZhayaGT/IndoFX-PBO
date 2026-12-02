package indofx.admin.service;

/**
 * Kontrak strategi perhitungan komisi platform (OCP & Polimorfisme).
 * Skema perhitungan baru dapat ditambahkan dengan membuat implementasi baru tanpa mengubah TransactionService.
 */
public interface CommissionPolicy {
    int calculateCommission(int grossAmount, double commissionPercent);
    int calculateCreatorNet(int grossAmount, double commissionPercent);
}
