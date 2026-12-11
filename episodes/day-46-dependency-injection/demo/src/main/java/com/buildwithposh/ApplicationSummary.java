package com.buildwithposh;

public record ApplicationSummary(
    long id, String name, String environment, int totalReplicas, int healthyReplicas) {
  public double healthPercentage() {
    return healthyReplicas * 100.0 / totalReplicas;
  }
}
