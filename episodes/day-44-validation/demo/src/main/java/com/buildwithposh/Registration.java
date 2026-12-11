package com.buildwithposh;

import jakarta.validation.constraints.*;

public record Registration(
    String name, String environment, int totalReplicas, int healthyReplicas) {

  public boolean isCountsValid() {
    return healthyReplicas <= totalReplicas;
  }
}
