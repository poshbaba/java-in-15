package com.buildwithposh;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
public class ApplicationController {
  private final ApplicationService service;

  public ApplicationController(ApplicationService service) {
    this.service = service;
  }

  @GetMapping("/applications")
  public List<ApplicationSummary> list(@RequestParam(required = false) String environment) {
    return service.findAll(environment);
  }

  @GetMapping("/applications/{id}")
  public ApplicationSummary find(@PathVariable long id) {
    return service.find(id);
  }

  @PostMapping("/applications")
  @ResponseStatus(HttpStatus.CREATED)
  public ApplicationSummary register(@Valid @RequestBody Registration request) {
    return service.register(request);
  }
}
