package indofx.admin.service;

import indofx.admin.AdminSession;
import indofx.admin.model.PlatformSetting;
import indofx.admin.repository.SettingRepository;

/**
 * Service untuk Pengaturan Sistem & Komisi Platform (Menu 8).
 * Menjaga sinkronisasi antara database platform_settings dan state aktif AdminSession.
 */
public class SettingService {
    private final SettingRepository settingRepository;

    public SettingService(SettingRepository settingRepository) {
        this.settingRepository = settingRepository;
    }

    public PlatformSetting loadActiveSetting() {
        PlatformSetting setting = settingRepository.getActiveSetting();
        AdminSession.updateSettings(
                setting.getCommissionPercent(),
                setting.getMinPayoutAmount(),
                setting.getPayoutPolicyNote()
        );
        return setting;
    }

    public boolean saveSetting(int commissionPercent, int minPayoutAmount, String policyNote, Integer adminId) {
        PlatformSetting setting = new PlatformSetting(commissionPercent, minPayoutAmount, policyNote);
        boolean saved = settingRepository.saveSetting(setting, adminId);
        if (saved) {
            AdminSession.updateSettings(
                    setting.getCommissionPercent(),
                    setting.getMinPayoutAmount(),
                    setting.getPayoutPolicyNote()
            );
        }
        return saved;
    }
}
