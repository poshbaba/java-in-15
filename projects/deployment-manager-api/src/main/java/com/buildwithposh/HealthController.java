package com.buildwithposh;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class HealthController {
  private final ApplicationRepository repository;

  public HealthController(ApplicationRepository repository) {
    this.repository = repository;
  }

  @GetMapping("/health")
  public ResponseEntity<String> health() {
    try {
      repository.count();
      return ResponseEntity.ok("UP");
    } catch (org.springframework.dao.DataAccessException ex) {
      return ResponseEntity.status(503).body("DOWN");
    }
  }
}
