package com.dev.tn.repository;

import com.dev.tn.entity.CalendarEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CalendarEventRepository extends JpaRepository<CalendarEvent, Long> {

    //Trouver tous les événements entre deux dates (utile pour affichage calendrier)
    List<CalendarEvent> findByStartDateBetween(LocalDateTime start, LocalDateTime end);

    //Trouver un événement par intervention associée
    CalendarEvent findByInterventionId(Long interventionId);

    //  Lister tous les événements ordonnés par date de début
    List<CalendarEvent> findAllByOrderByStartDateAsc();
}
