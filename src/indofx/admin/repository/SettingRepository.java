package indofx.admin.repository;

import indofx.admin.model.PlatformSetting;

/**
 * Kontrak repository untuk pengaturan sistem & komisi platform (Menu 8).
 */
public interface SettingRepository {
    PlatformSetting getActiveSetting();
    boolean saveSetting(PlatformSetting setting, Integer updatedBy);
}
