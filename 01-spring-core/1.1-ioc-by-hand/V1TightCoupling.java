public class V1TightCoupling {

  static class EmailSender {
    void send(String to, String message) {
      System.out.println("EMAIL to " + to + ": " + message);
    }
  }

  static class StudentService {
    private final EmailSender sender = new EmailSender();

    void register(String name) {
      System.out.println("Saved student " + name);
      sender.send(name, "Welcome!");
    }
  }

  public static void main(String[] args) {
    StudentService service = new StudentService();
    service.register("Asha");
  }
}