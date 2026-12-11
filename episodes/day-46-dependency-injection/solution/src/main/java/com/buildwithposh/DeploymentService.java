package com.buildwithposh;

import org.springframework.stereotype.Service;

@Service
public class DeploymentService {
  public String status() {
    return "Simulation ready";
  }
}
