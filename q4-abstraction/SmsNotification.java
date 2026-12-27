// Name: Adebase Kelvin Awinsongya | Student ID: 22485042 | Question 4: Abstraction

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
        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int len = getMessage().length();
        int parts = (len == 0) ? 1 : (int) Math.ceil(len / 160.0);
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled SMS to " + getRecipient() + " for " + dateTime;
    }
}