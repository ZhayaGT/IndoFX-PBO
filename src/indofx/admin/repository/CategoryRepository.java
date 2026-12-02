package indofx.admin.repository;

import indofx.admin.model.Category;

/**
 * Kontrak repository untuk manajemen kategori aset (Menu 3).
 * Menerapkan Interface Segregation Principle dengan mewarisi CrudRepository.
 */
public interface CategoryRepository extends CrudRepository<Category> {
}
