package adapter;

public class LegacyEmailService {

    public void sendMail(String text) {
        System.out.println("📧 [Legacy Email System]");
        System.out.println("   Sending email...");
        System.out.println("   Content: " + text);
        System.out.println("   ✅ Email sent successfully!");
    }
}