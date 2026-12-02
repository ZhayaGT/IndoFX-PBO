package indofx.admin.service;

import indofx.admin.model.Category;
import indofx.admin.repository.CategoryRepository;
import java.util.List;

/**
 * Service untuk CRUD Kategori Aset (Menu 3).
 */
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> listAll() {
        return categoryRepository.findAll();
    }

    public Category saveCategory(int id, String name, String slug, boolean active) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama kategori wajib diisi.");
        }
        String cleanSlug = (slug == null || slug.trim().isEmpty())
                ? name.trim().toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "")
                : slug.trim().toLowerCase();

        Category category = new Category(id, name.trim(), cleanSlug, active, 0);
        categoryRepository.save(category);
        return category;
    }

    public boolean deleteCategory(int id) {
        return categoryRepository.delete(id);
    }
}
