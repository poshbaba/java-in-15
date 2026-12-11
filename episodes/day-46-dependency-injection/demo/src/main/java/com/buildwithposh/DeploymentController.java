package com.buildwithposh;

import org.springframework.web.bind.annotation.*;

@RestController
public class DeploymentController {
  private final DeploymentService service;

  public DeploymentController(DeploymentService service) {
    this.service = service;
  }

  @GetMapping("/deployment-status")
  public String status() {
    return service.status();
  }
}
