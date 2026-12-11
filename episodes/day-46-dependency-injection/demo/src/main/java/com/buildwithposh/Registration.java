package com.buildwithposh;

import jakarta.validation.constraints.*;

public record Registration(
    @NotBlank String name,
    @Pattern(regexp = "DEV|QA|STG|PROD") @NotNull String environment,
    @Positive int totalReplicas,
    @PositiveOrZero int healthyReplicas) {
  @AssertTrue(message = "healthyReplicas must not exceed totalReplicas")
  public boolean isCountsValid() {
    return healthyReplicas <= totalReplicas;
  }
}
