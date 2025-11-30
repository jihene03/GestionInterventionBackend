package com.dev.tn.entity;

import com.dev.tn.enums.Priority;
import com.dev.tn.enums.RequestStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "notification")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    @Column(name = "is_read")
    private boolean read;


    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private RequestStatus status;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    // ✅ Destinataire de la notification (un seul User)
    @ManyToOne

    private User destinataire;

    // ✅ Notification liée à une seule Request
    @ManyToOne

    private Request request;
}