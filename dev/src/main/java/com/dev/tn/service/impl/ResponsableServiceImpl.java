package com.dev.tn.service.impl;

import com.dev.tn.entity.Intervention;
import com.dev.tn.entity.Request;
import com.dev.tn.entity.User;
import com.dev.tn.enums.InterventionStatus;
import com.dev.tn.enums.RequestStatus;
import com.dev.tn.enums.Role;
import com.dev.tn.repository.InterventionRepository;
import com.dev.tn.repository.RequestRepository;
import com.dev.tn.repository.UserRepository;
import com.dev.tn.service.IResponsableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ResponsableServiceImpl implements IResponsableService {

    @Autowired
    private RequestRepository requestRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private InterventionRepository interventionRepository;

    @Override
    public Request validerDemande(Long requestId) {
        Request demande = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));

        demande.setStatus(RequestStatus.VALIDEE);
        return requestRepository.save(demande);
    }

    /**
     * Affecter une demande à un ingénieur ET planifier l'intervention
     */
    @Override
    @Transactional
    public Request assignerDemandeAIngenieur(Long demandeId, Long ingenieurId, LocalDateTime plannedAt) {
        Request demande = requestRepository.findById(demandeId)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));
        User ingenieur = userRepository.findById(ingenieurId)
                .orElseThrow(() -> new RuntimeException("Ingénieur introuvable"));

        // 🔹 Assignation de la demande
        demande.setAssignedEngineer(ingenieur);
        demande.setStatus(RequestStatus.EN_COURS);
        requestRepository.save(demande);

        // 🔹 Création de l’intervention liée
        Intervention intervention = new Intervention();
        intervention.setRequest(demande);
        intervention.setEngineer(ingenieur);
        intervention.setStartDate(plannedAt);
        intervention.setStatus(InterventionStatus.PLANIFIEE);

        interventionRepository.save(intervention);

        return demande;
    }

    @Override
    public List<Request> getAllRequests() {
        return requestRepository.findAll();
    }

    @Override
    public Request updateStatus(Long id, RequestStatus status) {
        Request request = requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found with id " + id));
        request.setStatus(status);
        return requestRepository.save(request);
    }

    @Override
    public List<User> getAllIngenieurs() {
        return userRepository.findByRole(Role.INGENIEUR);
    }



    @Override
    public void deleteEngineer(Long engineerId) {
        userRepository.deleteById(engineerId);
    }
}