package com.buildwithposh;

import org.springframework.web.bind.annotation.*;

@RestController
public class SummaryController {
  @GetMapping("/application")
  public java.util.Map<String, String> summary() {
    return java.util.Map.of("name", "booking-api");
  }
}
