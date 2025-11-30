package com.dev.tn.entity;

import com.dev.tn.enums.InterventionStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Intervention {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;

    private LocalDateTime startDate;

    private LocalDateTime endDate;

    @Enumerated(EnumType.STRING)
    private InterventionStatus status;

    // ✅ Lien vers la demande concernée
    @ManyToOne

    private Request request;

    // ✅ Lien vers l'ingénieur qui réalise l’intervention
    @ManyToOne

    private User engineer;

    // ✅ Lien vers l’événement calendrier associé
    @OneToOne(mappedBy = "intervention", cascade = CascadeType.ALL)
    private CalendarEvent calendarEvent;
}
