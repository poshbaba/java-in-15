package com.buildwithposh;

public record DeploymentSummary(long id, long applicationId, String decision, String result) {}
