package com.dev.tn.entity;

import com.dev.tn.enums.Priority;
import com.dev.tn.enums.RequestStatus;
import com.dev.tn.enums.RequestType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Request {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "update_at", nullable = false)
    private LocalDateTime updatedAt;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    private RequestStatus status;

    @Enumerated(EnumType.STRING)
    private RequestType type;

    // Utilisateur client qui a créé la demande
    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    @JsonIgnoreProperties({"requests", "assignedRequests", "interventions", "notifications"})
    private User client;

    // Ingénieur assigné à la demande
    @ManyToOne
    @JoinColumn(name = "assigned_engineer_id")
    @JsonIgnoreProperties({"requests", "assignedRequests", "interventions", "notifications"})
    private User assignedEngineer;

    // Liste des interventions liées à cette demande
    @OneToMany(mappedBy = "request", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties({"request"})
    private List<Intervention> interventions;

    // Liste des notifications liées à cette demande
    @OneToMany(mappedBy = "request", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties({"request"})
    private List<Notification> notifications;
}
