package indofx.admin.config;

import indofx.admin.repository.AssetRepository;
import indofx.admin.repository.CategoryRepository;
import indofx.admin.repository.PayoutRepository;
import indofx.admin.repository.PostgresAssetRepository;
import indofx.admin.repository.PostgresCategoryRepository;
import indofx.admin.repository.PostgresPayoutRepository;
import indofx.admin.repository.PostgresReportRepository;
import indofx.admin.repository.PostgresSettingRepository;
import indofx.admin.repository.PostgresTransactionRepository;
import indofx.admin.repository.PostgresUserRepository;
import indofx.admin.repository.ReportRepository;
import indofx.admin.repository.SettingRepository;
import indofx.admin.repository.TransactionRepository;
import indofx.admin.repository.UserRepository;
import indofx.admin.service.AssetModerationService;
import indofx.admin.service.AuthService;
import indofx.admin.service.CategoryService;
import indofx.admin.service.CommissionPolicy;
import indofx.admin.service.DashboardService;
import indofx.admin.service.PasswordMatcher;
import indofx.admin.service.PayoutService;
import indofx.admin.service.PlainTextPasswordMatcher;
import indofx.admin.service.ReportService;
import indofx.admin.service.SettingService;
import indofx.admin.service.StandardCommissionPolicy;
import indofx.admin.service.TransactionService;
import indofx.admin.service.UserService;

/**
 * Factory terpusat untuk perakitan objek Repository dan Service (Dependency Injection / DIP).
 */
public class ServiceFactory {
    private static final DatabaseConnection DB = new PostgresConnection();

    public static DatabaseConnection getDatabaseConnection() {
        return DB;
    }

    public static UserRepository createUserRepository() {
        return new PostgresUserRepository(DB);
    }

    public static CategoryRepository createCategoryRepository() {
        return new PostgresCategoryRepository(DB);
    }

    public static AssetRepository createAssetRepository() {
        return new PostgresAssetRepository(DB);
    }

    public static ReportRepository createReportRepository() {
        return new PostgresReportRepository(DB);
    }

    public static TransactionRepository createTransactionRepository() {
        return new PostgresTransactionRepository(DB);
    }

    public static PayoutRepository createPayoutRepository() {
        return new PostgresPayoutRepository(DB);
    }

    public static SettingRepository createSettingRepository() {
        return new PostgresSettingRepository(DB);
    }

    public static AuthService createAuthService() {
        PasswordMatcher matcher = new PlainTextPasswordMatcher();
        return new AuthService(createUserRepository(), matcher);
    }

    public static DashboardService createDashboardService() {
        return new DashboardService(
                createAssetRepository(),
                createUserRepository(),
                createTransactionRepository()
        );
    }

    public static AssetModerationService createAssetModerationService() {
        return new AssetModerationService(createAssetRepository());
    }

    public static CategoryService createCategoryService() {
        return new CategoryService(createCategoryRepository());
    }

    public static UserService createUserService() {
        return new UserService(createUserRepository());
    }

    public static ReportService createReportService() {
        return new ReportService(createReportRepository());
    }

    public static TransactionService createTransactionService() {
        CommissionPolicy policy = new StandardCommissionPolicy();
        return new TransactionService(createTransactionRepository(), policy);
    }

    public static PayoutService createPayoutService() {
        return new PayoutService(createPayoutRepository());
    }

    public static SettingService createSettingService() {
        return new SettingService(createSettingRepository());
    }
}