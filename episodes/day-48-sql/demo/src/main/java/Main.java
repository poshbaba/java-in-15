import java.nio.file.*;
import java.sql.*;

public class Main {
  public static void execute(Connection connection, String sql) throws Exception {
    try (Statement statement = connection.createStatement()) {
      for (String part : sql.split(";")) {
        if (part.isBlank()) continue;
        if (statement.execute(part))
          try (ResultSet rows = statement.getResultSet()) {
            while (rows.next())
              System.out.println(
                  rows.getString(1)
                      + " | "
                      + rows.getString(2)
                      + " | "
                      + rows.getInt(3)
                      + " | "
                      + rows.getInt(4));
          }
      }
    }
  }

  public static void main(String[] args) throws Exception {
    String url = System.getenv("DB_URL"),
        user = System.getenv("DB_USER"),
        password = System.getenv("DB_PASSWORD");
    if (url == null || user == null || password == null)
      throw new IllegalArgumentException(
          "Set DB_URL, DB_USER and DB_PASSWORD for the disposable course database");
    try (Connection connection = DriverManager.getConnection(url, user, password)) {
      execute(connection, Files.readString(Path.of("lesson.sql")));
    }
  }
}
