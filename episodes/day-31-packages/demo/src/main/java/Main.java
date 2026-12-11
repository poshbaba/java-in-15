import com.buildwithposh.application.Application;
import com.buildwithposh.service.SummaryService;

public class Main {
  public static void main(String[] args) {
    System.out.println(new SummaryService().summarize(new Application("booking-api", "QA")));
  }
}
