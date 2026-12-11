package com.buildwithposh;

import org.springframework.web.bind.annotation.*;

@RestController
public class SummaryController {
  @GetMapping("/application")
  public ApplicationSummary summary() {
    return new ApplicationSummary(1, "booking-api", "QA", 20, 19);
  }
}
