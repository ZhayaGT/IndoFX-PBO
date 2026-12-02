package indofx.admin.model;

/**
 * Model Entitas Kategori Aset (Menu 3: Manajemen Kategori Aset).
 * Menerapkan konsep Inheritance (mewarisi BaseEntity), Enkapsulasi, dan Polimorfisme (getEntityCode).
 */
public class Category extends BaseEntity {
    private String name;
    private String slug;
    private boolean active;
    private int assetCount;

    public Category() {
        this.active = true;
    }

    public Category(int id, String name, String slug, boolean active, int assetCount) {
        this.id = id;
        setName(name);
        setSlug(slug);
        this.active = active;
        this.assetCount = Math.max(0, assetCount);
    }

    @Override
    public String getEntityCode() {
        return String.format("KAT-%02d", id);
    }

    public String getStatusLabel() {
        return active ? "Aktif" : "Nonaktif";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = (name == null) ? "" : name.trim();
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = (slug == null) ? "" : slug.trim().toLowerCase();
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getAssetCount() {
        return assetCount;
    }

    public void setAssetCount(int assetCount) {
        this.assetCount = Math.max(0, assetCount);
    }
}
