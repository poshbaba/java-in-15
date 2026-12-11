package com.buildwithposh;

import jakarta.persistence.*;

@Entity
@Table(
    name = "applications",
    uniqueConstraints = @UniqueConstraint(name = "uq_application_name", columnNames = "name"))
public class ApplicationEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  @Column(nullable = false)
  private String environment;

  @Column(nullable = false)
  private int totalReplicas;

  @Column(nullable = false)
  private int healthyReplicas;

  protected ApplicationEntity() {}

  public ApplicationEntity(String name, String environment, int total, int healthy) {
    this.name = name;
    this.environment = environment;
    this.totalReplicas = total;
    this.healthyReplicas = healthy;
  }

  public ApplicationSummary summary() {
    return new ApplicationSummary(id, name, environment, totalReplicas, healthyReplicas);
  }
}
