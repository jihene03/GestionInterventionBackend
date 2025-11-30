package com.dev.tn.controller;

import com.dev.tn.entity.Intervention;
import com.dev.tn.entity.Request;
import com.dev.tn.enums.RequestStatus;
import com.dev.tn.service.IIngenieurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/ingenieur") // correspond au frontend et SecurityConfig
public class IngenieurController {

    @Autowired
    private IIngenieurService ingenieurService;

    // 1. Consulter les demandes assignées à un ingénieur
    @GetMapping("/{engineerId}/requests")
    public ResponseEntity<List<Request>> getRequestsForEngineer(@PathVariable Long engineerId) {
        List<Request> requests = ingenieurService.getRequestsForEngineer(engineerId);
        return ResponseEntity.ok(requests);
    }

    // 2. Modifier l’état d’une demande
    @PutMapping("/requests/{requestId}/status")
    public ResponseEntity<Request> updateRequestStatus(
            @PathVariable Long requestId,
            @RequestParam String status) { // <-- on reçoit le status comme String
        // Convertir le String en Enum
        RequestStatus newStatus;
        try {
            newStatus = RequestStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build(); // status invalide
        }

        Request updatedRequest = ingenieurService.updateRequestStatus(requestId, newStatus);
        return ResponseEntity.ok(updatedRequest);
    }

    // 3. Valider la fin d’une intervention
    @PutMapping("/interventions/{interventionId}/validate-end")
    public ResponseEntity<Intervention> validateEndOfIntervention(@PathVariable Long interventionId) {
        Intervention intervention = ingenieurService.validateEndOfIntervention(interventionId);
        return ResponseEntity.ok(intervention);
    }
}
