package com.buildwithposh;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
public class HttpExamples {
  @GetMapping("/examples/application")
  public String get() {
    return "Retrieved example";
  }

  @PostMapping("/examples/application")
  @ResponseStatus(HttpStatus.CREATED)
  public String post() {
    return "Created example";
  }

  @PutMapping("/examples/application")
  public String put() {
    return "Replaced example";
  }

  @DeleteMapping("/examples/application")
  public ResponseEntity<Void> delete() {
    return ResponseEntity.noContent().build();
  }
}
