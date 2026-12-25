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

  public Long getId() {
    return id;
  }

  public Long getBookId() {
    return bookId;
  }

  public Long getMemberId() {
    return memberId;
  }

  public LocalDate getIssueDate() {
    return issueDate;
  }

  public LocalDate getDueDate() {
    return dueDate;
  }

  public LocalDate getReturnDate() {
    return returnDate;
  }

  public Status getStatus() {
    return status;
  }

  public BigDecimal getFine() {
    return fine;
  }

  public void setIssueDate(LocalDate issueDate) {
    this.issueDate = issueDate;
  }

  public void setDueDate(LocalDate dueDate) {
    this.dueDate = dueDate;
  }

  public void setFine(BigDecimal fine) {
    this.fine = fine;
  }

  public void setReturnDate(LocalDate returnDate) {
    this.returnDate = returnDate;
  }

  public void setStatus(Status status) {
    this.status = status;
  }

  public void setBookId(Long bookId) {
    this.bookId = bookId;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public void setMemberId(Long memberId) {
    this.memberId = memberId;
  }
}
