package com.supriya.shelfwise.model;

import java.time.LocalDate;

public class Member {
  private Long id;
  private String name;
  private String email;
  private MembershipType membershipType;
  private boolean active;
  private LocalDate joinedOn;

  public enum MembershipType {
    BASIC, PREMIUM
  }

  public String getEmail() {
    return email;
  }

  public Long getId() {
    return id;
  }

  public LocalDate getJoinedOn() {
    return joinedOn;
  }

  public MembershipType getMembershipType() {
    return membershipType;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public boolean isActive() {
    return active;
  }

  public void setActive(boolean active) {
    this.active = active;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public void setJoinedOn(LocalDate joinedOn) {
    this.joinedOn = joinedOn;
  }

  public void setMembershipType(MembershipType membershipType) {
    this.membershipType = membershipType;
  }

}