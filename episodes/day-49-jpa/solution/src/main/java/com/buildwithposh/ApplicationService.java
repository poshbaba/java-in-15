package com.buildwithposh;

import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@org.springframework.stereotype.Service
public class ApplicationService {
  private final ApplicationRepository repository;

  public ApplicationService(ApplicationRepository repository) {
    this.repository = repository;
  }

  public List<ApplicationSummary> findAll(String environment) {
    return repository.findAll().stream()
        .map(ApplicationEntity::summary)
        .filter(a -> environment == null || a.environment().equals(environment))
        .toList();
  }

  public ApplicationSummary find(long id) {
    return repository
        .findById(id)
        .orElseThrow(
            () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Application not found"))
        .summary();
  }

  public ApplicationSummary register(Registration request) {
    String name = request.name().trim().toLowerCase(Locale.ROOT);
    if (repository.existsByName(name))
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Application name already exists");
    return repository
        .saveAndFlush(
            new ApplicationEntity(
                name, request.environment(), request.totalReplicas(), request.healthyReplicas()))
        .summary();
  }
}
