// Name: Adebase Kelvin Awinsongya | Student ID: 22485042 | Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "Reminder: DCIT 201 Object-Oriented Programming assignment submission closes tomorrow evening. "
                + "Please ensure all four folders, your README file, and your GitHub repository link are verified before uploading the ZIP file to Sakai.";

        service.add(new SmsNotification("0241234567", "Lecture moved to Room N1 at 10:00 AM."));
        service.add(new SmsNotification("0559876543", longSms));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your semester registration has been confirmed."));
        service.add(new PushNotification("tok_ug_student_98765", "New grade posted for DCIT 201."));
        service.add(new EmailNotification("invalid-email.com", "This should fail validation."));

        System.out.println("--- Sending All Notifications ---");
        double totalCost = service.sendAll();
        System.out.printf("%nTotal Cost of Valid Notifications: GHS %.2f%n", totalCost);

        System.out.println("\n--- Scheduling Valid Schedulable Notifications ---");
        service.scheduleAll("2026-12-28 08:00");
    }
}