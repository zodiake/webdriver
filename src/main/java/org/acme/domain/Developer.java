package org.acme.domain;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Developer extends PanacheEntity {
  public String name;
  public String skill;

  public Developer() {
    this.name = "Default Name";
    this.skill = "Default Skill";
  }
}
