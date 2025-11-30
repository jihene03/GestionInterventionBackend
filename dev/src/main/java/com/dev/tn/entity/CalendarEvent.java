package com.dev.tn.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class CalendarEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description; // ✅ corrigé ici

    private LocalDateTime startDate;

    private LocalDateTime endDate;

    // ✅ Lien vers l’intervention associée (relation unidirectionnelle ou bidirectionnelle)
    @OneToOne
    private Intervention intervention;
}
