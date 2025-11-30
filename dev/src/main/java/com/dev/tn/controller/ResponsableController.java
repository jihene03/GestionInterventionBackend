package com.dev.tn.controller;

import com.dev.tn.dto.InterventionDTO;
import com.dev.tn.dto.UserDTO;
import com.dev.tn.entity.Request;
import com.dev.tn.entity.User;
import com.dev.tn.enums.RequestStatus;
import com.dev.tn.service.IResponsableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/responsable")
public class ResponsableController {

    @Autowired
    private IResponsableService responsableService;

    // ---------- DEMANDES ----------
    @PutMapping("/demande/{id}/status")
    public ResponseEntity<Request> updateStatus(@PathVariable Long id, @RequestParam RequestStatus status) {
        Request updated = responsableService.updateStatus(id, status);
        return ResponseEntity.ok(updated);
    }

    @PutMapping("/demande/{id}/assigner/{ingenieurId}")
    public ResponseEntity<Request> assignerDemande(
            @PathVariable Long id,
            @PathVariable Long ingenieurId,
            @RequestBody InterventionDTO dto
    ) {
        Request updated = responsableService.assignerDemandeAIngenieur(id, ingenieurId, dto.getPlannedAt());
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/demandes")
    public ResponseEntity<List<Request>> getAllDemandes() {
        List<Request> demandes = responsableService.getAllRequests();
        return ResponseEntity.ok(demandes);
    }
    @GetMapping("/ING") public ResponseEntity<List<UserDTO>> getAllIngenieurs() {
        List<UserDTO> ingenieurs = responsableService.getAllIngenieurs()
                .stream() .map(UserDTO::fromUser) .
                toList(); return ResponseEntity.ok(ingenieurs);
    }



}
