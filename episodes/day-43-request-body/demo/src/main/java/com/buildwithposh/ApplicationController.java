package com.buildwithposh;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
public class ApplicationController {
  private long nextId = 1;

  @PostMapping("/applications")
  @ResponseStatus(HttpStatus.CREATED)
  public synchronized ApplicationSummary register(@RequestBody Registration request) {
    return new ApplicationSummary(
        nextId++,
        request.name(),
        request.environment(),
        request.totalReplicas(),
        request.healthyReplicas());
  }
}
