package com.br.fiap.SmartManagement.service;

import com.br.fiap.SmartManagement.dto.request.MeetingRequestDTO;
import com.br.fiap.SmartManagement.dto.response.MeetingResponseDTO;
import com.br.fiap.SmartManagement.entity.Meeting;
import com.br.fiap.SmartManagement.exception.ResourceNotFoundException;
import com.br.fiap.SmartManagement.mapper.MeetingMapper;
import com.br.fiap.SmartManagement.repository.MeetingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MeetingService {

    private final MeetingRepository meetingRepository;

    public MeetingService(MeetingRepository meetingRepository) {
        this.meetingRepository = meetingRepository;
    }

    // CREATE
    public MeetingResponseDTO create(MeetingRequestDTO dto) {
        Meeting meeting = MeetingMapper.toEntity(dto);
        Meeting saved = meetingRepository.save(meeting);
        return MeetingMapper.toResponse(saved);
    }

    // READ - by ID
    public MeetingResponseDTO findById(Long id) {
        Meeting meeting = meetingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Meeting not found with id: " + id));

        return MeetingMapper.toResponse(meeting);
    }

    // READ - all
    public List<MeetingResponseDTO> findAll() {
        return meetingRepository.findAll()
                .stream()
                .map(MeetingMapper::toResponse)
                .toList();
    }

    // UPDATE
    public MeetingResponseDTO update(Long id, MeetingRequestDTO dto) {
        Meeting meeting = meetingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Meeting not found with id: " + id));

        MeetingMapper.updateEntity(meeting, dto);
        Meeting updated = meetingRepository.save(meeting);

        return MeetingMapper.toResponse(updated);
    }

    // DELETE
    public void delete(Long id) {
        Meeting meeting = meetingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Meeting not found with id: " + id));

        meetingRepository.delete(meeting);
    }
}
