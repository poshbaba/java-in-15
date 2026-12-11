import com.buildwithposh.service.DeploymentService;

public class Main {
  public static void main(String[] args) {
    System.out.println(new DeploymentService().deploy("booking-api"));
  }
}
