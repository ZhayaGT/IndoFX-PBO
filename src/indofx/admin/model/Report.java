package indofx.admin.model;

/**
 * Model Entitas Tiket Laporan Masalah & Pengajuan Kreator (Menu 5: Persetujuan & Laporan).
 * Menerapkan Inheritance (BaseEntity), Enkapsulasi, dan Polimorfisme (getEntityCode).
 */
public class Report extends BaseEntity {
    private int reporterId;
    private String reporterName;
    private String reporterDisplayName;
    private String reporterRole;
    private String reporterEmail;
    private Integer assetId;
    private String assetTitle;
    private String reportType;
    private String subject;
    private String description;
    private String status;
    private String adminNote;

    public Report() {
        this.status = "DITINJAU";
    }

    @Override
    public String getEntityCode() {
        return "RPT-" + id;
    }

    public String getReporterSummary() {
        String display = (reporterDisplayName != null && !reporterDisplayName.isEmpty())
                ? reporterDisplayName
                : reporterName;
        return display + " (" + reporterRole + ") — " + reporterEmail;
    }

    public String getFormattedDate() {
        if (createdAt == null) {
            return "-";
        }
        return createdAt.length() >= 10 ? createdAt.substring(0, 10) : createdAt;
    }

    public int getReporterId() {
        return reporterId;
    }

    public void setReporterId(int reporterId) {
        this.reporterId = reporterId;
    }

    public String getReporterName() {
        return reporterName;
    }

    public void setReporterName(String reporterName) {
        this.reporterName = reporterName;
    }

    public String getReporterDisplayName() {
        return reporterDisplayName;
    }

    public void setReporterDisplayName(String reporterDisplayName) {
        this.reporterDisplayName = reporterDisplayName;
    }

    public String getReporterRole() {
        return reporterRole;
    }

    public void setReporterRole(String reporterRole) {
        this.reporterRole = reporterRole;
    }

    public String getReporterEmail() {
        return reporterEmail;
    }

    public void setReporterEmail(String reporterEmail) {
        this.reporterEmail = reporterEmail;
    }

    public Integer getAssetId() {
        return assetId;
    }

    public void setAssetId(Integer assetId) {
        this.assetId = assetId;
    }

    public String getAssetTitle() {
        return assetTitle;
    }

    public void setAssetTitle(String assetTitle) {
        this.assetTitle = assetTitle;
    }

    public String getReportType() {
        return reportType;
    }

    public void setReportType(String reportType) {
        this.reportType = reportType;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAdminNote() {
        return adminNote;
    }

    public void setAdminNote(String adminNote) {
        this.adminNote = adminNote;
    }
}
