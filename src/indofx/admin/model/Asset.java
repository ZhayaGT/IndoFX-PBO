package indofx.admin.model;

/**
 * Model Entitas Aset Digital (Menu 1: Dashboard & Menu 2: Moderasi Aset).
 * Menerapkan Inheritance (BaseEntity), Enkapsulasi, dan Relasi Kelas (Asosiasi ke Category & Kreator).
 */
public class Asset extends BaseEntity {
    private int sellerId;
    private String creatorName;
    private String creatorEmail;
    private int categoryId;
    private String categoryName;
    private String title;
    private String specification;
    private int price;
    private String status;
    private String adminNote;
    private Integer reviewedBy;

    public Asset() {
        this.status = "PENDING";
    }

    @Override
    public String getEntityCode() {
        return "AST-" + id;
    }

    public String getFormattedPrice() {
        return "Rp " + String.format("%,d", price).replace(',', '.');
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

    public String getCreatorEmail() {
        return creatorEmail;
    }

    public void setCreatorEmail(String creatorEmail) {
        this.creatorEmail = creatorEmail;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = (title == null) ? "" : title.trim();
    }

    public String getSpecification() {
        return specification;
    }

    public void setSpecification(String specification) {
        this.specification = (specification == null) ? "" : specification.trim();
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        if (price < 0) {
            throw new IllegalArgumentException("Harga aset tidak boleh negatif.");
        }
        this.price = price;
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

    public Integer getReviewedBy() {
        return reviewedBy;
    }

    public void setReviewedBy(Integer reviewedBy) {
        this.reviewedBy = reviewedBy;
    }
}
