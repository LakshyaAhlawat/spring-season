public class V2Injection {

    interface MessageSender {
        void send(String to, String message);
    }

    static class EmailSender implements MessageSender {
        public void send(String to, String message) {
            System.out.println("EMAIL to " + to + ": " + message);
        }
    }

    static class SmsSender implements MessageSender {
        public void send(String to, String message) {
            System.out.println("SMS to " + to + ": " + message);
        }
    }

    static class StudentService {
        private final MessageSender sender;

        StudentService(MessageSender sender) {
            this.sender = sender;
        }

        void register(String name) {
            System.out.println("Saved student " + name);
            sender.send(name, "Welcome!");
        }
    }

    public static void main(String[] args) {
        MessageSender sender = new EmailSender();
        StudentService service = new StudentService(sender);
        service.register("Asha");
    }
}