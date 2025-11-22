package com.br.fiap.SmartManagement.dto.response;

import java.time.LocalDateTime;

public class MeetingResponseDTO {

    private Long meetingId;
    private Long organizerId;
    private String title;
    private String description;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String inviteeEmails;
    private String googleEventId;
    private LocalDateTime createdAt;

    public MeetingResponseDTO(Long meetingId, Long organizerId, String title,
                              String description, LocalDateTime startTime,
                              LocalDateTime endTime, String inviteeEmails,
                              String googleEventId, LocalDateTime createdAt) {
        this.meetingId = meetingId;
        this.organizerId = organizerId;
        this.title = title;
        this.description = description;
        this.startTime = startTime;
        this.endTime = endTime;
        this.inviteeEmails = inviteeEmails;
        this.googleEventId = googleEventId;
        this.createdAt = createdAt;
    }
    // Getters e Setters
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
