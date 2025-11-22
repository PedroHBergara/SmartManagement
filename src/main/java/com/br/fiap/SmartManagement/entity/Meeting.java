package com.br.fiap.SmartManagement.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "MEETINGS")  // ← MUDANÇA AQUI (maiúsculo)
public class Meeting {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "meetings_seq")
    @SequenceGenerator(name = "meetings_seq", sequenceName = "MEETINGS_SEQ", allocationSize = 1)
    @Column(name = "MEETING_ID")
    private Long meetingId;

    @Column(name = "ORGANIZER_ID", nullable = false)  // ← ADICIONE name
    private Long organizerId;

    @Column(name = "TITLE", nullable = false, length = 200)  // ← ADICIONE name e length
    private String title;

    @Column(name = "DESCRIPTION", length = 1000)  // ← MUDE de TEXT para length
    private String description;

    @Column(name = "START_TIME", nullable = false)  // ← ADICIONE name
    private LocalDateTime startTime;

    @Column(name = "END_TIME", nullable = false)  // ← ADICIONE name
    private LocalDateTime endTime;

    @Column(name = "INVITEE_EMAILS", length = 2000)  // ← ADICIONE name e length
    private String inviteeEmails;

    @Column(name = "GOOGLE_EVENT_ID", length = 200)  // ← ADICIONE name e length
    private String googleEventId;

    @Column(name = "CREATED_AT", updatable = false)  // ← ADICIONE name
    private LocalDateTime createdAt;

    public Meeting() {
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // Getters e Setters (mantém tudo igual)
    public Long getMeetingId() { return meetingId; }
    public void setMeetingId(Long meetingId) { this.meetingId = meetingId; }

    public Long getOrganizerId() { return organizerId; }
    public void setOrganizerId(Long organizerId) { this.organizerId = organizerId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public String getInviteeEmails() { return inviteeEmails; }
    public void setInviteeEmails(String inviteeEmails) { this.inviteeEmails = inviteeEmails; }

    public String getGoogleEventId() { return googleEventId; }
    public void setGoogleEventId(String googleEventId) { this.googleEventId = googleEventId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}