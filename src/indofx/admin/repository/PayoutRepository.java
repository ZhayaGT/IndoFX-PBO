package indofx.admin.repository;

import indofx.admin.model.Payout;
import java.util.List;

/**
 * Kontrak repository untuk verifikasi pencairan dana kreator (Menu 7).
 */
public interface PayoutRepository extends ReadRepository<Payout> {
    List<Payout> search(String keyword, String statusFilter);
    int countByStatus(String status);
    boolean updateVerificationStatus(int payoutId, String status, String transferReference, Integer reviewerId);
}
