package com.buildwithposh;

import jakarta.persistence.*;

@Entity
@Table(name = "deployments")
public class DeploymentEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private long applicationId;
  private String decision;
  private String result;

  protected DeploymentEntity() {}

  public DeploymentEntity(long applicationId, String decision, String result) {
    this.applicationId = applicationId;
    this.decision = decision;
    this.result = result;
  }

  public DeploymentSummary summary() {
    return new DeploymentSummary(id, applicationId, decision, result);
  }
}
