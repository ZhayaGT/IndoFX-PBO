package indofx.admin.service;

import indofx.admin.model.Report;
import indofx.admin.repository.ReportRepository;
import java.util.List;

/**
 * Service untuk Persetujuan Pengajuan Kreator & Laporan Masalah (Menu 5).
 */
public class ReportService {
    private final ReportRepository reportRepository;

    public ReportService(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    public List<Report> searchReports(String keyword) {
        return reportRepository.search(keyword);
    }

    public Report getById(int reportId) {
        return reportRepository.findById(reportId);
    }

    public int countPending() {
        return reportRepository.countByStatus("DITINJAU");
    }

    public boolean markResolved(int reportId, String adminNote, Integer reviewerId) {
        return reportRepository.updateStatus(reportId, "SELESAI", adminNote, reviewerId);
    }

    public boolean markRejected(int reportId, String adminNote, Integer reviewerId) {
        return reportRepository.updateStatus(reportId, "DITOLAK", adminNote, reviewerId);
    }
}
