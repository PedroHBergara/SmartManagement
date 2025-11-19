package com.br.fiap.SmartManagement.mapper;

import com.br.fiap.SmartManagement.dto.request.MeetingRequestDTO;
import com.br.fiap.SmartManagement.dto.response.MeetingResponseDTO;
import com.br.fiap.SmartManagement.entity.Meeting;

public class MeetingMapper {

    // DTO → Entidade (para criação)
    public static Meeting toEntity(MeetingRequestDTO dto) {
        Meeting meeting = new Meeting();

        meeting.setOrganizerId(dto.getOrganizerId());
        meeting.setTitle(dto.getTitle());
        meeting.setDescription(dto.getDescription());
        meeting.setStartTime(dto.getStartTime());
        meeting.setEndTime(dto.getEndTime());
        meeting.setInviteeEmails(dto.getInviteeEmails());

        return meeting;
    }

    // Atualização da entidade (PUT/PATCH)
    public static void updateEntity(Meeting meeting, MeetingRequestDTO dto) {
        if (dto.getTitle() != null)
            meeting.setTitle(dto.getTitle());

        if (dto.getDescription() != null)
            meeting.setDescription(dto.getDescription());

        if (dto.getStartTime() != null)
            meeting.setStartTime(dto.getStartTime());

        if (dto.getEndTime() != null)
            meeting.setEndTime(dto.getEndTime());

        if (dto.getInviteeEmails() != null)
            meeting.setInviteeEmails(dto.getInviteeEmails());
    }

    // Entidade → DTO (para retornar a resposta)
    public static MeetingResponseDTO toResponse(Meeting meeting) {
        return new MeetingResponseDTO(
                meeting.getMeetingId(),
                meeting.getOrganizerId(),
                meeting.getTitle(),
                meeting.getDescription(),
                meeting.getStartTime(),
                meeting.getEndTime(),
                meeting.getInviteeEmails(),
                meeting.getGoogleEventId(),
                meeting.getCreatedAt()
        );
    }
}
