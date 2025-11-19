package com.br.fiap.SmartManagement.repository;

import com.br.fiap.SmartManagement.entity.Meeting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MeetingRepository extends JpaRepository<Meeting, Long> {

    // Buscar reuniões por organizador
    List<Meeting> findByOrganizerId(Long organizerId);

    // Buscar reuniões por título contendo parte do texto (opcional)
    List<Meeting> findByTitleContainingIgnoreCase(String title);
}
