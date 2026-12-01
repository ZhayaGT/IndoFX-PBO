package indofx.admin;

import javax.swing.JFrame;
import javax.swing.JLabel;

/**
 * Helper navigasi terpusat antar-halaman Menu 1..8 dan proses Logout ke FrmLogin.
 */
public final class AdminNav {

    private AdminNav() {
    }

    public static void applyAdminLabel(JLabel lblAdmin) {
        if (lblAdmin != null) {
            lblAdmin.setText("Admin: " + AdminSession.getDisplayName());
        }
    }

    public static void openMenu(JFrame currentFrame, int menuNumber) {
        JFrame target;
        switch (menuNumber) {
            case 1 -> target = new FrmDashboard();
            case 2 -> target = new FrmModerasiAset();
            case 3 -> target = new FrmKategoriAset();
            case 4 -> target = new FrmManajemenPengguna();
            case 5 -> target = new FrmLaporan();
            case 6 -> target = new FrmTransaksi();
            case 7 -> target = new FrmPencairan();
            case 8 -> target = new FrmPengaturan();
            default -> {
                return;
            }
        }
        target.setVisible(true);
        if (currentFrame != null) {
            currentFrame.dispose();
        }
    }

    public static void logout(JFrame currentFrame) {
        DlgLogout dialog = new DlgLogout(currentFrame, true);
        dialog.setVisible(true);
        if (dialog.isConfirmed()) {
            AdminSession.clear();
            new FrmLogin().setVisible(true);
            if (currentFrame != null) {
                currentFrame.dispose();
            }
        }
    }
}
