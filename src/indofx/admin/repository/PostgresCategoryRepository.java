package indofx.admin.repository;

import indofx.admin.config.DatabaseConnection;
import indofx.admin.model.Category;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementasi PostgreSQL untuk CategoryRepository (Menu 3: Kategori Aset).
 */
public class PostgresCategoryRepository extends AbstractPostgresRepository implements CategoryRepository {

    public PostgresCategoryRepository(DatabaseConnection db) {
        super(db);
    }

    private Category mapRow(ResultSet rs) throws SQLException {
        return new Category(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("slug"),
                rs.getBoolean("is_active"),
                rs.getInt("asset_count")
        );
    }

    @Override
    public Category findById(int id) {
        String sql = "SELECT id, name, slug, is_active, asset_count FROM public.v_categories_summary WHERE id = ?";
        try {
            Connection conn = getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return mapRow(rs);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Category> findAll() {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT id, name, slug, is_active, asset_count FROM public.v_categories_summary ORDER BY id ASC";
        try {
            Connection conn = getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void save(Category category) {
        try {
            Connection conn = getConnection();
            if (category.getId() <= 0 || findById(category.getId()) == null) {
                String sql = "INSERT INTO public.categories (name, slug, is_active) VALUES (?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sql, new String[]{"id"})) {
                    ps.setString(1, category.getName());
                    ps.setString(2, category.getSlug());
                    ps.setBoolean(3, category.isActive());
                    ps.executeUpdate();
                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (rs.next()) {
                            category.setId(rs.getInt(1));
                        }
                    }
                }
            } else {
                String sql = "UPDATE public.categories SET name = ?, slug = ?, is_active = ? WHERE id = ?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, category.getName());
                    ps.setString(2, category.getSlug());
                    ps.setBoolean(3, category.isActive());
                    ps.setInt(4, category.getId());
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menyimpan kategori: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM public.categories WHERE id = ?";
        try {
            Connection conn = getConnection();
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Kategori tidak bisa dihapus karena masih digunakan oleh aset.", e);
        }
    }
}
