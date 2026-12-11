package com.buildwithposh.service;

public class DeploymentService {
  public String deploy(String name) {
    return format(name);
  }

  private String format(String name) {
    return "Deploying " + name;
  }
}
