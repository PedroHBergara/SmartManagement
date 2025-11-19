package com.br.fiap.SmartManagement.controller;

import com.br.fiap.SmartManagement.dto.request.MeetingRequestDTO;
import com.br.fiap.SmartManagement.dto.response.MeetingResponseDTO;
import com.br.fiap.SmartManagement.service.MeetingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/meetings")
public class MeetingController {

    private final MeetingService meetingService;

    public MeetingController(MeetingService meetingService) {
        this.meetingService = meetingService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<?> create(@RequestBody MeetingRequestDTO dto) {
        System.out.println("DTO RECEBIDO = " + dto);
        return ResponseEntity.ok().build();
    }


    // READ (find by id)
    @GetMapping("/{id}")
    public ResponseEntity<MeetingResponseDTO> findById(@PathVariable Long id) {
        MeetingResponseDTO response = meetingService.findById(id);
        return ResponseEntity.ok(response);
    }

    // READ (list all)
    @GetMapping
    public ResponseEntity<List<MeetingResponseDTO>> findAll() {
        List<MeetingResponseDTO> list = meetingService.findAll();
        return ResponseEntity.ok(list);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<MeetingResponseDTO> update(
            @PathVariable Long id,
            @RequestBody MeetingRequestDTO dto
    ) {
        MeetingResponseDTO response = meetingService.update(id, dto);
        return ResponseEntity.ok(response);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        meetingService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
