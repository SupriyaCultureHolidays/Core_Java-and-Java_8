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
}