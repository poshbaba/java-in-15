package com.buildwithposh.service;

import com.buildwithposh.application.Application;

public class SummaryService {
  public String summarize(Application app) {
    return app.getName() + " -> " + app.getEnvironment();
  }
}
