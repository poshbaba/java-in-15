import static org.junit.jupiter.api.Assertions.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import org.junit.jupiter.api.Test;

class ProgramTest {
  @Test
  void outputMatches() throws Exception {
    PrintStream previous = System.out;
    PrintStream previousError = System.err;
    ByteArrayOutputStream logBytes = new ByteArrayOutputStream();
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    try {
      System.setOut(new PrintStream(bytes, true, StandardCharsets.UTF_8));
      System.setErr(new PrintStream(logBytes, true, StandardCharsets.UTF_8));
      Main.main(new String[0]);
    } finally {
      System.setOut(previous);
      System.setErr(previousError);
    }
    assertEquals(
        Files.readString(Path.of("expected-output.txt")), bytes.toString(StandardCharsets.UTF_8));
    assertTrue(
        logBytes
            .toString(StandardCharsets.UTF_8)
            .contains("INFO Main - Application booking-api health 95%: Approved"));
    assertTrue(
        logBytes
            .toString(StandardCharsets.UTF_8)
            .contains("WARN Main - Application payment-api health 85%: Review required"));
  }
}
