package com.supriya.shelfwise.model;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Loan {
  private Long id;
  private Long bookId;
  private Long memberId;
  private LocalDate issueDate;
  private LocalDate dueDate;
  private LocalDate returnDate;
  private Status status;
  private BigDecimal fine;
  public enum Status {
    ACTIVE, RETURNED
  }
}
