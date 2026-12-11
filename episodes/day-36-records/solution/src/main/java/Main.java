public class Main {
  public static void main(String[] args) {
    ApplicationSummary summary = new ApplicationSummary("booking-api", "QA", 20, 19);
    System.out.println(
        summary.name()
            + " -> "
            + summary.environment()
            + ": "
            + summary.healthyReplicas()
            + "/"
            + summary.totalReplicas());
    System.out.println(
        "Equal values: " + summary.equals(new ApplicationSummary("booking-api", "QA", 20, 19)));
    DeploymentResult result =
        new DeploymentResult(summary.name(), summary.environment(), "SUCCESS");
    System.out.println(result.application() + ": " + result.status());
  }
}
