public class Application {
  private final String name, environment;
  private final double health;

  public Application(String name, String environment, double health) {
    this.name = name;
    this.environment = environment;
    this.health = health;
  }

  public String getName() {
    return name;
  }

  public String getEnvironment() {
    return environment;
  }

  public double getHealth() {
    return health;
  }
}
