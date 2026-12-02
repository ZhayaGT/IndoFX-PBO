package indofx.admin.repository;

import indofx.admin.model.TransactionItem;
import java.util.List;

/**
 * Kontrak repository read-only untuk monitoring transaksi & komisi (Menu 1 & Menu 6).
 */
public interface TransactionRepository extends ReadRepository<TransactionItem> {
    List<TransactionItem> search(String keyword);
    TransactionItem findByInvoice(String invoiceNumber);
    long getTotalGmv();
    long getTotalCommission();
    int countByStatus(String status);
}
