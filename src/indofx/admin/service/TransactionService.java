package indofx.admin.service;

import indofx.admin.model.TransactionItem;
import indofx.admin.repository.TransactionRepository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service untuk Monitoring Transaksi & Komisi (Menu 6).
 * Menerapkan Dependency Inversion & Polimorfisme melalui CommissionPolicy.
 */
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final CommissionPolicy commissionPolicy;

    public TransactionService(TransactionRepository transactionRepository, CommissionPolicy commissionPolicy) {
        this.transactionRepository = transactionRepository;
        this.commissionPolicy = commissionPolicy;
    }

    public List<TransactionItem> searchTransactions(String keyword) {
        return transactionRepository.search(keyword);
    }

    public TransactionItem findByInvoice(String invoiceNumber) {
        return transactionRepository.findByInvoice(invoiceNumber);
    }

    public Map<String, Long> getKpiSummary() {
        Map<String, Long> kpi = new HashMap<>();
        kpi.put("gmv", transactionRepository.getTotalGmv());
        kpi.put("commission", transactionRepository.getTotalCommission());
        kpi.put("lunas", (long) transactionRepository.countByStatus("LUNAS"));
        kpi.put("menunggu", (long) transactionRepository.countByStatus("MENUNGGU PEMBAYARAN"));
        return kpi;
    }

    public int calculateCommission(int grossAmount, double commissionPercent) {
        return commissionPolicy.calculateCommission(grossAmount, commissionPercent);
    }

    public int calculateCreatorNet(int grossAmount, double commissionPercent) {
        return commissionPolicy.calculateCreatorNet(grossAmount, commissionPercent);
    }
}
