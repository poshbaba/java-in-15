package com.buildwithposh;

import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class ApplicationController {
  private final List<ApplicationSummary> applications =
      List.of(
          new ApplicationSummary(1, "booking-api", "QA", 20, 19),
          new ApplicationSummary(2, "payment-api", "DEV", 20, 17));

  @GetMapping("/applications/{id}")
  public ApplicationSummary find(@PathVariable long id) {
    return applications.stream()
        .filter(a -> a.id() == id)
        .findFirst()
        .orElseThrow(
            () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Application not found"));
  }

  @GetMapping("/applications")
  public List<ApplicationSummary> list(@RequestParam(required = false) String environment) {
    return applications.stream()
        .filter(a -> environment == null || a.environment().equals(environment))
        .toList();
  }
}
