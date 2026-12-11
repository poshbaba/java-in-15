package com.buildwithposh;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class DeploymentController {
  public record DeploymentRequest(@Positive long applicationId) {}

  private final ApplicationService applications;
  private final DeploymentRepository deployments;

  public DeploymentController(ApplicationService applications, DeploymentRepository deployments) {
    this.applications = applications;
    this.deployments = deployments;
  }

  @PostMapping("/deployments")
  @ResponseStatus(HttpStatus.CREATED)
  public DeploymentSummary simulate(@Valid @RequestBody DeploymentRequest request) {
    ApplicationSummary app = applications.find(request.applicationId());
    double health = app.healthPercentage();
    String decision = health >= 95 ? "Approved" : health >= 80 ? "Review required" : "Rejected";
    return deployments
        .saveAndFlush(
            new DeploymentEntity(
                app.id(), decision, decision.equals("Approved") ? "SUCCESS" : "BLOCKED"))
        .summary();
  }

  @GetMapping("/deployments/{id}")
  public DeploymentSummary find(@PathVariable long id) {
    return deployments
        .findById(id)
        .orElseThrow(
            () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Deployment not found"))
        .summary();
  }
}
