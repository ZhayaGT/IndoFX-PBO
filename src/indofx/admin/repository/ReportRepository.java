package indofx.admin.repository;

import indofx.admin.model.Report;
import java.util.List;

/**
 * Kontrak repository untuk tiket laporan masalah & pengajuan kreator (Menu 5).
 */
public interface ReportRepository extends ReadRepository<Report> {
    List<Report> search(String keyword);
    int countByStatus(String status);
    boolean updateStatus(int reportId, String status, String adminNote, Integer reviewerId);
}
