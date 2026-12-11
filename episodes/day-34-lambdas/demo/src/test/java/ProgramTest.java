import static org.junit.jupiter.api.Assertions.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import org.junit.jupiter.api.Test;

class ProgramTest {
  @Test
  void outputMatches() throws Exception {
    PrintStream previous = System.out;
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    try {
      System.setOut(new PrintStream(bytes, true, StandardCharsets.UTF_8));
      Main.main(new String[0]);
    } finally {
      System.setOut(previous);
    }
    assertEquals(
        Files.readString(Path.of("expected-output.txt")), bytes.toString(StandardCharsets.UTF_8));
  }
}
