package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Ticket")
public class Ticket {
  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long ticketId;
  
  @Column(name = "subject", nullable = false)
  private String subject;
  
  @Column(name="description")
  private String description;
  
  @Column(name="status")
  private String status;
  
  @Column(name="assignedTo")
  private String assignedTo;

  public Ticket(Long ticketId, String subject, String description, String status, String assignedTo) {
    this.ticketId=ticketId;
    
    this.subject = subject;
    this.description = description;
    this.status = status;
    this.assignedTo = assignedTo;
  }

  public Long getTicketId() {
    return ticketId;
  }

  public void setTicketId(Long ticketId) {
    this.ticketId = ticketId;
  }

  public String getSubject() {
    return subject;
  }

  public void setSubject(String subject) {
    this.subject = subject;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public String getAssignedTo() {
    return assignedTo;
  }

  public void setAssignedTo(String assignedTo) {
    this.assignedTo = assignedTo;
  }
  

}

