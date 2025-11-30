package com.dev.tn.entity;

import com.dev.tn.enums.Role;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String password;

    // Un client peut créer plusieurs demandes
    @OneToMany(mappedBy = "client")
    @JsonIgnore
    private List<Request> requests;

    // Un ingénieur peut être assigné à plusieurs demandes
    @OneToMany(mappedBy = "assignedEngineer")
    @JsonIgnore
    private List<Request> assignedRequests;

    // Un ingénieur peut avoir plusieurs interventions
    @OneToMany(mappedBy = "engineer")
    @JsonIgnore
    private List<Intervention> interventions;

    // Un utilisateur peut recevoir plusieurs notifications
    @OneToMany(mappedBy = "destinataire")
    @JsonIgnore
    private List<Notification> notifications;
}
