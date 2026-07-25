package adapter;

public class EmailAdapter implements INotificationService {

    private LegacyEmailService legacyEmailService;

    public EmailAdapter() {
        this.legacyEmailService = new LegacyEmailService();
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("🔄 [Adapter] Converting notification to legacy email format...");
        legacyEmailService.sendMail(message);
        System.out.println("   ✅ Notification adapted and sent!");
    }
}