package indofx.admin;

import indofx.admin.model.User;

/**
 * Menyimpan state sesi admin yang sedang login dan pengaturan platform aktif.
 */
public final class AdminSession {

    private static User currentUser;
    private static int commissionPercent = 10;
    private static int minPayoutAmount = 100000;
    private static String payoutPolicyNote = "Pencairan dana diproses maksimal 1x24 jam kerja.";

    private AdminSession() {
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static Integer getCurrentUserId() {
        return (currentUser != null && currentUser.getId() > 0) ? currentUser.getId() : null;
    }

    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    public static String getDisplayName() {
        if (currentUser != null && currentUser.getName() != null && !currentUser.getName().trim().isEmpty()) {
            return currentUser.getName().trim();
        }
        return "Andi Pratama";
    }

    public static void clear() {
        currentUser = null;
    }

    public static int getCommissionPercent() {
        return commissionPercent;
    }

    public static int getMinPayoutAmount() {
        return minPayoutAmount;
    }

    public static String getPayoutPolicyNote() {
        return payoutPolicyNote;
    }

    public static void updateSettings(int commission, int minPayout, String policyNote) {
        commissionPercent = commission;
        minPayoutAmount = minPayout;
        payoutPolicyNote = policyNote;
    }
}
