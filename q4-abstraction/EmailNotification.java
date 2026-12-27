// Name: Adebase Kelvin Awinsongya | Student ID: 22485042 | Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) {
            return false;
        }
        int atIndex = r.indexOf('@');
        return atIndex > 0 && r.indexOf('.', atIndex) > atIndex + 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled Email to " + getRecipient() + " for " + dateTime;
    }
}