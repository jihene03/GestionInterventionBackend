package com.dev.tn.repository;

import com.dev.tn.entity.Intervention;
import com.dev.tn.enums.InterventionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface InterventionRepository extends JpaRepository<Intervention, Long> {

    //Trouver les interventions liées à une demande
    List<Intervention> findByRequestId(Long requestId);

    // Trouver les interventions selon le statut
    List<Intervention> findByStatus(InterventionStatus status);

    //Interventions planifiées dans une période
    List<Intervention> findByStartDateBetween(LocalDateTime start, LocalDateTime end);
}
