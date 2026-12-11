package com.buildwithposh;

import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@org.springframework.stereotype.Service
public class ApplicationService {
  private final Map<Long, ApplicationSummary> inventory = new LinkedHashMap<>();
  private long nextId = 1;

  public List<ApplicationSummary> findAll(String environment) {
    return inventory.values().stream()
        .filter(a -> environment == null || a.environment().equals(environment))
        .toList();
  }

  public ApplicationSummary find(long id) {
    ApplicationSummary app = inventory.get(id);
    if (app == null)
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Application not found");
    return app;
  }

  public ApplicationSummary register(Registration request) {
    String name = request.name().trim().toLowerCase(Locale.ROOT);
    if (inventory.values().stream().anyMatch(a -> a.name().equals(name)))
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Application name already exists");
    ApplicationSummary app =
        new ApplicationSummary(
            nextId++,
            name,
            request.environment(),
            request.totalReplicas(),
            request.healthyReplicas());
    inventory.put(app.id(), app);
    return app;
  }
}
