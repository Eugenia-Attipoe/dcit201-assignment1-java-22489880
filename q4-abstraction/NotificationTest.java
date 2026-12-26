public class NotificationTest {
  public static void main(String[] args) {
    NotificationService service = new NotificationService();

    service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
    service.add(new EmailNotification("ama@st.ug.edu.gh", "Your timetable is now available on Sakai."));
    service.add(new PushNotification("tok_abc12345", "Quiz tomorrow at 9am."));
    service.add(new EmailNotification("kofi.example.com", "Fees reminder."));
    service.add(new SmsNotification("0209876543", "Please register your courses. ".repeat(7)));

    double total = service.sendAll();
    System.out.printf("Total cost: GHS %.2f%n", total);
    service.scheduleAll("2027-01-11 08:00");
  }
}