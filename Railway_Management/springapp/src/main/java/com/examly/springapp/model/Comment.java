package com.examly.springapp.model;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

class Comment {
  
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long commentId;

  @Column(name="content")
  private String content;
  @Column(name="createdDate")
  private String createdDate;
  @Column(name="ticket")
  // @Many
  public String ticket;
  public Comment(Long commentId, String content, String createdDate, String ticket) {
    this.commentId = commentId;
    this.content = content;
    this.createdDate = createdDate;
    this.ticket = ticket;
  }
  public Long getCommentId() {
    return commentId;
  }
  public void setCommentId(Long commentId) {
    this.commentId = commentId;
  }
  public String getContent() {
    return content;
  }
  public void setContent(String content) {
    this.content = content;
  }
  public String getCreatedDate() {
    return createdDate;
  }
  public void setCreatedDate(String createdDate) {
    this.createdDate = createdDate;
  }
  public String getTicket() {
    return ticket;
  }
  public void setTicket(String ticket) {
    this.ticket = ticket;
  }

}

