package com.buildwithposh.application;

public class Application {
  private final String name;
  private final String environment;

  public Application(String name, String environment) {
    this.name = name;
    this.environment = environment;
  }

  public String getName() {
    return name;
  }

  public String getEnvironment() {
    return environment;
  }
}
