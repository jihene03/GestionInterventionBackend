package com.dev.tn.repository;

import com.dev.tn.entity.Request;
import com.dev.tn.enums.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RequestRepository extends JpaRepository<Request, Long> {
    // Utilisez @Query avec les bons noms de colonnes
    @Query("SELECT r FROM Request r WHERE r.client.id = :clientId ORDER BY r.createdAt DESC")
    List<Request> findByClientIdOrderByCreatedAtDesc(@Param("clientId") Long clientId);

    // Trouver les demandes créées par un client
    List<Request> findByClientId(Long clientId);

    // Trouver les demandes assignées à un ingénieur
    List<Request> findByAssignedEngineerId(Long engineerId);

    // Filtrer par statut (EN_ATTENTE, EN_COURS, TERMINE)
    List<Request> findByStatus(RequestStatus status);

    //Demandes d’un client avec un statut spécifique
    List<Request> findByClientIdAndStatus(Long clientId, RequestStatus status);

    //Rechercher par mot-clé dans le titre
    List<Request> findByTitleContainingIgnoreCase(String keyword);

    List<Request> findByClient_Id(Long clientId);
}
