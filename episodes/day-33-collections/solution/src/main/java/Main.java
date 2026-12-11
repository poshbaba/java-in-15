import java.util.*;

public class Main {
  public static void main(String[] args) {
    List<String> applications = new ArrayList<>();
    applications.add("booking-api");
    applications.add("payment-api");
    Set<String> environments = new LinkedHashSet<>();
    environments.add("QA");
    environments.add("QA");
    Map<String, String> inventory = new LinkedHashMap<>();
    inventory.put("booking-api", "QA");
    System.out.println("Applications: " + applications);
    System.out.println("Unique environments: " + environments);
    System.out.println("Booking environment: " + inventory.get("booking-api"));
    Set<String> names = new LinkedHashSet<>();
    System.out.println("First registration: " + names.add("booking-api"));
    System.out.println("Duplicate registration: " + names.add("booking-api"));
  }
}
