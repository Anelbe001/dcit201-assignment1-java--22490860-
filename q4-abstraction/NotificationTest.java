// Name: Benjamin Adjei-Duah Nelson | Student ID: <22490860> | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Class moved to Balme Library."));
        service.add(new SmsNotification("0551112222",
                "Reminder: Your DCIT 201 assignment is due soon. Please ensure you commit at least five times to your public GitHub repository, include a complete README.md, and upload the downloaded ZIP to Sakai."));
        service.add(new EmailNotification("student@ug.edu.gh", "Interim Assessment schedule published."));
        service.add(new EmailNotification("invalid-email", "This should fail."));
        service.add(new PushNotification("tok_abcdef12345", "New announcement on Sakai."));

        double total = service.sendAll();
        System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n%n", total);
        service.scheduleAll("2026-12-22 08:00");
    }
}
