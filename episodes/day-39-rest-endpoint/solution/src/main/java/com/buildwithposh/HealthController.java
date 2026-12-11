package com.buildwithposh;

import org.springframework.web.bind.annotation.*;

@RestController
public class HealthController {
  @GetMapping("/health")
  public String health() {
    return "UP";
  }

  @GetMapping("/welcome")
  public String welcome() {
    return "Welcome to Java in 15 Minutes with Build with Posh";
  }
}
