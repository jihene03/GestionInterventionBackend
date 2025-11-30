package com.dev.tn.controller;
import com.dev.tn.entity.Request;
import com.dev.tn.entity.User;
import com.dev.tn.enums.Priority;
import com.dev.tn.enums.RequestStatus;
import com.dev.tn.enums.Role;
import com.dev.tn.service.IClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/client")
public class ClientController {
    @Autowired
    private IClientService clientService;
    @PostMapping("/demande")
    public ResponseEntity<?> createRequest(@RequestBody Request request) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            if (authentication == null || !authentication.isAuthenticated()) {
                return ResponseEntity.status(401).body("Utilisateur non authentifié");
            }

            String username = authentication.getName();
            User currentUser = clientService.findUserByUsername(username);

            if (currentUser == null) {
                return ResponseEntity.status(404).body("Utilisateur introuvable.");
            }

            if (currentUser.getRole() != Role.CLIENT) {
                return ResponseEntity.status(403).body("Accès refusé : Seul un client peut créer une demande.");
            }

            // ✅ LOGS pour déboguer
            System.out.println("🔧 Requête reçue : " + request);
            System.out.println("🔧 Client associé : " + currentUser.getName() + " (ID: " + currentUser.getId() + ")");

            // ✅ Assure-toi que le statut est bien défini
            request.setStatus(RequestStatus.EN_ATTENTE);

            // ✅ Associe le client
            request.setClient(currentUser);

            // ✅ Dates
            LocalDateTime now = LocalDateTime.now();
            request.setCreatedAt(now);
            request.setUpdatedAt(now);
            // ✅ Sauvegarde
            Request createdRequest = clientService.createRequest(request);

            // ✅ Succès
            return ResponseEntity.ok(createdRequest);

        } catch (Exception e) {
            e.printStackTrace(); // 🔥 Affiche l'erreur complète dans la console
            return ResponseEntity.status(500).body("Erreur serveur : " + e.getMessage());
        }
    }






    @GetMapping("/demandes")
    public ResponseEntity<List<Request>> getClientRequests() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated()) {
                return ResponseEntity.status(401).body(null);
            }

            String username = authentication.getName(); // c’est l’email du user
            User client = clientService.findUserByUsername(username);

            if (client == null) {
                return ResponseEntity.status(404).body(null);
            }

            // Vérification rôle
            if (client.getRole() != Role.CLIENT) {
                return ResponseEntity.status(403).body(null);
            }

            Long clientId = client.getId(); // ✅ ID correct du client
            System.out.println("Client connecté: " + client.getName() + " | ID: " + clientId);

            // Récupération des demandes
            List<Request> demandes = clientService.getClientRequests(clientId);
            System.out.println("Nombre de demandes trouvées: " + demandes.size());

            return ResponseEntity.ok(demandes);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(null);
        }
    }



    // 3. Obtenir uniquement le statut d’une demande
    @GetMapping("/demande/{id}/status")
    public ResponseEntity<String> getRequestStatus(@PathVariable Long id) {
        Request demande = clientService.getRequestById(id);
        return ResponseEntity.ok(demande.getStatus().name());
    }

}
