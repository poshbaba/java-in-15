import java.util.List;

public class Main {
  public static void main(String[] args) {
    List<Application> inventory =
        List.of(
            new Application("booking-api", "PROD", 95),
            new Application("payment-api", "QA", 100),
            new Application("catalog-api", "PROD", 79));
    List<String> names =
        inventory.stream()
            .filter(app -> app.getHealth() >= 95)
            .filter(app -> app.getEnvironment().equals("PROD"))
            .map(app -> app.getName())
            .toList();
    System.out.println("Selected: " + names);
    System.out.println("Original size: " + inventory.size());
  }
}
