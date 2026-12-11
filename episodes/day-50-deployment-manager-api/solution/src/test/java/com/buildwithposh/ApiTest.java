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
  static final io.zonky.test.db.postgres.embedded.EmbeddedPostgres PG;

  static {
    try {
      PG = io.zonky.test.db.postgres.embedded.EmbeddedPostgres.builder().setPort(0).start();
    } catch (Exception e) {
      throw new ExceptionInInitializerError(e);
    }
  }

  @org.springframework.test.context.DynamicPropertySource
  static void database(org.springframework.test.context.DynamicPropertyRegistry r) {
    r.add("spring.datasource.url", () -> PG.getJdbcUrl("postgres", "postgres"));
    r.add("spring.datasource.username", () -> "postgres");
    r.add("spring.datasource.password", () -> "");
  }

  @org.junit.jupiter.api.AfterAll
  static void stop() throws Exception {
    PG.close();
  }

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
    try (var connection = PG.getPostgresDatabase().getConnection();
        var s = connection.createStatement();
        var rs = s.executeQuery("SELECT count(*) FROM applications")) {
      rs.next();
      assertEquals(1, rs.getInt(1));
    }
    long appId = id(created.body());
    var deployed = call("POST", "/deployments", "{\"applicationId\":" + appId + "}");
    assertEquals(201, deployed.statusCode());
    assertTrue(deployed.body().contains("Approved"));
    assertTrue(deployed.body().contains("SUCCESS"));
    assertEquals(200, call("GET", "/deployments/" + id(deployed.body()), null).statusCode());
    var review =
        call(
            "POST",
            "/applications",
            GOOD.replace("booking-api", "review-api")
                .replace("\"healthyReplicas\":19", "\"healthyReplicas\":17"));
    var blocked = call("POST", "/deployments", "{\"applicationId\":" + id(review.body()) + "}");
    assertTrue(blocked.body().contains("Review required"));
    assertTrue(blocked.body().contains("BLOCKED"));
    var rejected =
        call(
            "POST",
            "/applications",
            GOOD.replace("booking-api", "reject-api")
                .replace("\"healthyReplicas\":19", "\"healthyReplicas\":15"));
    assertTrue(
        call("POST", "/deployments", "{\"applicationId\":" + id(rejected.body()) + "}")
            .body()
            .contains("Rejected"));
    assertEquals(404, call("POST", "/deployments", "{\"applicationId\":999999}").statusCode());
    assertEquals(404, call("GET", "/deployments/999999", null).statusCode());
    int[] healthyCounts = {799, 800, 949, 950};
    String[] decisions = {"Rejected", "Review required", "Review required", "Approved"};
    for (int i = 0; i < healthyCounts.length; i++) {
      String body =
          "{\"name\":\"boundary-"
              + healthyCounts[i]
              + "\",\"environment\":\"PROD\",\"totalReplicas\":1000,\"healthyReplicas\":"
              + healthyCounts[i]
              + "}";
      var registration = call("POST", "/applications", body);
      assertEquals(201, registration.statusCode());
      var outcome =
          call("POST", "/deployments", "{\"applicationId\":" + id(registration.body()) + "}");
      assertTrue(outcome.body().contains(decisions[i]), outcome.body());
      assertTrue(outcome.body().contains(i == 3 ? "SUCCESS" : "BLOCKED"), outcome.body());
    }
    assertEquals(
        400,
        call(
                "POST",
                "/applications",
                GOOD.replace("\"healthyReplicas\":19", "\"healthyReplicas\":-1"))
            .statusCode());
    int initialPort = port;
    try (var restarted =
        new org.springframework.boot.builder.SpringApplicationBuilder(CourseApplication.class)
            .run(
                "--server.port=0",
                "--spring.datasource.url=" + PG.getJdbcUrl("postgres", "postgres"),
                "--spring.datasource.username=postgres",
                "--spring.datasource.password=")) {
      port =
          ((org.springframework.boot.web.server.context.WebServerApplicationContext) restarted)
              .getWebServer()
              .getPort();
      assertTrue(call("GET", "/applications?environment=QA", null).body().contains("booking-api"));
    } finally {
      port = initialPort;
    }
  }
}
