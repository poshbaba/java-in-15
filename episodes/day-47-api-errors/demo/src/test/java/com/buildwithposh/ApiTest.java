package com.buildwithposh;

import static org.junit.jupiter.api.Assertions.*;

import java.net.*;
import java.net.http.*;
import java.time.Duration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ApiTest {
  @LocalServerPort int port;
  @Autowired ConfigurableApplicationContext context;
  static final String GOOD =
      """
      {"name":"booking-api","environment":"QA","totalReplicas":20,"healthyReplicas":19}
      """
          .trim();

  HttpResponse<String> call(String method, String path, String body) throws Exception {
    try (HttpClient client =
        HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build()) {
      var request =
          HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + path))
              .timeout(Duration.ofSeconds(10))
              .header("Content-Type", "application/json")
              .method(
                  method,
                  body == null
                      ? HttpRequest.BodyPublishers.noBody()
                      : HttpRequest.BodyPublishers.ofString(body))
              .build();
      return client.send(request, HttpResponse.BodyHandlers.ofString());
    }
  }

  static long id(String json) {
    var m = java.util.regex.Pattern.compile("\"id\":([0-9]+)").matcher(json);
    assertTrue(m.find(), json);
    return Long.parseLong(m.group(1));
  }

  @Test
  void lessonBehavior() throws Exception {
    assertEquals(200, call("GET", "/health", null).statusCode());
    assertEquals("UP", call("GET", "/health", null).body());
    var created = call("POST", "/applications", GOOD);
    assertEquals(201, created.statusCode());
    assertTrue(created.body().contains("booking-api"));
    assertEquals(400, call("POST", "/applications", GOOD.replace("booking-api", " ")).statusCode());
    assertEquals(
        400,
        call(
                "POST",
                "/applications",
                GOOD.replace("\"healthyReplicas\":19", "\"healthyReplicas\":21"))
            .statusCode());
    assertEquals(
        400,
        call("POST", "/applications", GOOD.replace("\"totalReplicas\":20", "\"totalReplicas\":0"))
            .statusCode());
    assertTrue(call("GET", "/applications?environment=QA", null).body().contains("booking-api"));
    assertEquals("[]", call("GET", "/applications?environment=PROD", null).body());
    assertEquals(404, call("GET", "/applications/999999", null).statusCode());
    assertEquals(
        409,
        call("POST", "/applications", GOOD.replace("booking-api", "BOOKING-API")).statusCode());
    assertTrue(call("GET", "/applications/999999", null).body().contains("NOT_FOUND"));
    assertTrue(call("POST", "/applications", "{").body().contains("INVALID_REQUEST"));
  }
}
