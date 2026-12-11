import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
  private static final Logger log = LoggerFactory.getLogger(Main.class);

  public static void main(String[] args) {
    log.info("Application {} health {}%: {}", "booking-api", 95, "Approved");
    log.warn("Application {} health {}%: {}", "payment-api", 85, "Review required");
    System.out.println("Logging complete");
  }
}
