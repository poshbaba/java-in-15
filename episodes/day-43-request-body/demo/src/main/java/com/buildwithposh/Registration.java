package com.buildwithposh;

public record Registration(
    String name, String environment, int totalReplicas, int healthyReplicas) {}
