import java.net.URI;
import java.net.http.*;
import java.time.Duration;

public class HealthProbe {
  public static void main(String[] args) throws Exception {
    String url = args.length == 0 ? "http://127.0.0.1:8080/health" : args[0];
    try (HttpClient client =
        HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(3)).build()) {
      var response =
          client.send(
              HttpRequest.newBuilder(URI.create(url)).timeout(Duration.ofSeconds(5)).GET().build(),
              HttpResponse.BodyHandlers.ofString());
      if (response.statusCode() != 200 || !response.body().equals("UP"))
        throw new IllegalStateException("Health endpoint failed");
    }
  }
}
