// Name: Benjamin Adjei-Duah Nelson | Student ID: <22490860> | Question 4
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int chunks = (int) Math.ceil(getMessage().length() / 160.0);
        return chunks * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "[SMS] Scheduled for " + dateTime + " to " + getRecipient();
    }
}

