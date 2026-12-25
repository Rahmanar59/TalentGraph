package com.talentgraph.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String message;

    private String type;

    private boolean read = false;

    private Instant createdAt = Instant.now();

    public Long getId() { return id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long v) { userId = v; }

    public String getTitle() { return title; }
    public void setTitle(String v) { title = v; }

    public String getMessage() { return message; }
    public void setMessage(String v) { message = v; }

    public String getType() { return type; }
    public void setType(String v) { type = v; }

    public boolean isRead() { return read; }
    public void setRead(boolean v) { read = v; }

    public Instant getCreatedAt() { return createdAt; }
}