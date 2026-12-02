package indofx.admin.service;

import indofx.admin.model.User;
import indofx.admin.repository.UserRepository;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service untuk Manajemen Pengguna & Kreator (Menu 4).
 * Memanfaatkan Java Collections (List & Map) untuk penghitungan statistik role/status.
 */
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> searchUsers(String keyword, String roleFilter) {
        return userRepository.search(keyword, roleFilter);
    }

    public Map<String, Integer> getUserStats() {
        List<User> allUsers = userRepository.findAll();
        int total = allUsers.size();
        int kreator = 0;
        int pembeli = 0;
        int suspended = 0;

        for (User u : allUsers) {
            if ("Kreator".equalsIgnoreCase(u.getRole())) {
                kreator++;
            } else if ("Pembeli".equalsIgnoreCase(u.getRole())) {
                pembeli++;
            }
            if (!u.isActive()) {
                suspended++;
            }
        }

        Map<String, Integer> stats = new HashMap<>();
        stats.put("total", total);
        stats.put("kreator", kreator);
        stats.put("pembeli", pembeli);
        stats.put("suspended", suspended);
        return stats;
    }

    public boolean updateRoleAndStatus(int userId, String role, boolean active) {
        return userRepository.updateRoleAndStatus(userId, role, active);
    }
}
