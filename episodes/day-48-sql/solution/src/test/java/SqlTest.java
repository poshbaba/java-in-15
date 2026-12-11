import static org.junit.jupiter.api.Assertions.*;

import java.io.*;
import java.nio.file.*;
import java.sql.*;
import org.junit.jupiter.api.Test;

class SqlTest {
  @Test
  void realPostgresBehavior() throws Exception {
    try (var pg = io.zonky.test.db.postgres.embedded.EmbeddedPostgres.start();
        var connection = pg.getPostgresDatabase().getConnection()) {
      var previous = System.out;
      var bytes = new ByteArrayOutputStream();
      try {
        System.setOut(new PrintStream(bytes, true, "UTF-8"));
        Main.execute(connection, Files.readString(Path.of("lesson.sql")));
      } finally {
        System.setOut(previous);
      }
      assertEquals(Files.readString(Path.of("expected-output.txt")), bytes.toString("UTF-8"));
      try (var s = connection.createStatement()) {
        assertThrows(
            SQLException.class,
            () -> s.executeUpdate("INSERT INTO course_sql_applications VALUES ('bad','QA',0,0)"));
        assertThrows(
            SQLException.class,
            () -> s.executeUpdate("INSERT INTO course_sql_applications VALUES ('bad','QA',3,4)"));
        assertThrows(
            SQLException.class,
            () ->
                s.executeUpdate(
                    "INSERT INTO course_sql_applications VALUES ('booking-api','QA',3,3)"));
        assertEquals(
            1, s.executeUpdate("DELETE FROM course_sql_applications WHERE name='payment-api'"));
      }
    }
  }
}
