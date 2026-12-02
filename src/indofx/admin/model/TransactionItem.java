package indofx.admin.model;

/**
 * Model Entitas Item Monitoring Transaksi & Komisi (Menu 6: Monitoring Transaksi).
 * Memetakan baris dari view public.v_transactions_monitoring.
 */
public class TransactionItem extends BaseEntity {
    private int transactionId;
    private String invoiceNumber;
    private String status;
    private double commissionRate;
    private String paidAt;
    private int buyerId;
    private String buyerName;
    private String buyerEmail;
    private int assetId;
    private String assetTitle;
    private String creatorName;
    private int grossAmount;
    private int commissionAmount;
    private int creatorNetAmount;

    @Override
    public String getEntityCode() {
        return invoiceNumber != null ? invoiceNumber : ("TRX-" + transactionId);
    }

    public String getBuyerDisplay() {
        return buyerName + " (" + buyerEmail + ")";
    }

    public String getFormattedGrossAmount() {
        return "Rp " + String.format("%,d", grossAmount).replace(',', '.');
    }

    public String getFormattedDate() {
        String source = (paidAt != null && !paidAt.isEmpty()) ? paidAt : createdAt;
        if (source == null) {
            return "-";
        }
        return source.length() >= 10 ? source.substring(0, 10) : source;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(double commissionRate) {
        this.commissionRate = commissionRate;
    }

    public String getPaidAt() {
        return paidAt;
    }

    public void setPaidAt(String paidAt) {
        this.paidAt = paidAt;
    }

    public int getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(int buyerId) {
        this.buyerId = buyerId;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    public String getBuyerEmail() {
        return buyerEmail;
    }

    public void setBuyerEmail(String buyerEmail) {
        this.buyerEmail = buyerEmail;
    }

    public int getAssetId() {
        return assetId;
    }

    public void setAssetId(int assetId) {
        this.assetId = assetId;
    }

    public String getAssetTitle() {
        return assetTitle;
    }

    public void setAssetTitle(String assetTitle) {
        this.assetTitle = assetTitle;
    }

    public String getCreatorName() {
        return creatorName;
    }

    public void setCreatorName(String creatorName) {
        this.creatorName = creatorName;
    }

    public int getGrossAmount() {
        return grossAmount;
    }

    public void setGrossAmount(int grossAmount) {
        this.grossAmount = grossAmount;
    }

    public int getCommissionAmount() {
        return commissionAmount;
    }

    public void setCommissionAmount(int commissionAmount) {
        this.commissionAmount = commissionAmount;
    }

    public int getCreatorNetAmount() {
        return creatorNetAmount;
    }

    public void setCreatorNetAmount(int creatorNetAmount) {
        this.creatorNetAmount = creatorNetAmount;
    }
}
