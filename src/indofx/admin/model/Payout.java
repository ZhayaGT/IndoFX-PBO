package indofx.admin.model;

/**
 * Model Entitas Pengajuan Pencairan Dana Kreator (Menu 7: Verifikasi Pencairan).
 * Menerapkan Inheritance (BaseEntity), Enkapsulasi, dan Polimorfisme (getEntityCode).
 */
public class Payout extends BaseEntity {
    private int sellerId;
    private String creatorName;
    private String bankName;
    private String accountNumber;
    private String accountHolder;
    private int amount;
    private String status;
    private String transferReference;

    public Payout() {
        this.status = "PENDING";
    }

    @Override
    public String getEntityCode() {
        return "WD-" + id;
    }

    public String getBankAccountSummary() {
        return bankName + " - " + accountNumber + " (" + accountHolder + ")";
    }

    public String getFormattedAmount() {
        return "Rp " + String.format("%,d", amount).replace(',', '.');
    }

    public int getSellerId() {
        return sellerId;
    }

    public void setSellerId(int sellerId) {
        this.sellerId = sellerId;
    }

    public String getCreatorName() {
        return creatorName;
    }

    public void setCreatorName(String creatorName) {
        this.creatorName = creatorName;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Nominal pencairan harus lebih dari 0.");
        }
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTransferReference() {
        return transferReference;
    }

    public void setTransferReference(String transferReference) {
        this.transferReference = transferReference;
    }
}
