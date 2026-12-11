import java.util.function.Predicate;

public class Main {
  public static void main(String[] args) {
    Predicate<Application> selected = app -> app.getEnvironment().equals("QA");
    Application booking = new Application("booking-api", "PROD", 95);
    Application payment = new Application("payment-api", "QA", 85);
    System.out.println("booking-api: " + selected.test(booking));
    System.out.println("payment-api: " + selected.test(payment));
  }
}
