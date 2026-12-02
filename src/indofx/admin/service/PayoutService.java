package indofx.admin.service;

import indofx.admin.model.Payout;
import indofx.admin.repository.PayoutRepository;
import java.util.List;

/**
 * Service untuk Verifikasi Pencairan Dana Kreator (Menu 7).
 */
public class PayoutService {
    private final PayoutRepository payoutRepository;

    public PayoutService(PayoutRepository payoutRepository) {
        this.payoutRepository = payoutRepository;
    }

    public List<Payout> searchPayouts(String keyword, String statusFilter) {
        return payoutRepository.search(keyword, statusFilter);
    }

    public int countPending() {
        return payoutRepository.countByStatus("PENDING");
    }

    public boolean confirmTransfer(int payoutId, String transferReference, Integer reviewerId) {
        return payoutRepository.updateVerificationStatus(payoutId, "SELESAI", transferReference, reviewerId);
    }

    public boolean rejectPayout(int payoutId, String reason, Integer reviewerId) {
        return payoutRepository.updateVerificationStatus(payoutId, "DITOLAK", reason, reviewerId);
    }
}
