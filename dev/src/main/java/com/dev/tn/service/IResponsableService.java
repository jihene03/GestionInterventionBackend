package com.dev.tn.service;

import com.dev.tn.entity.Request;
import com.dev.tn.entity.User;
import com.dev.tn.enums.RequestStatus;

import java.time.LocalDateTime;
import java.util.List;

public interface IResponsableService {
    Request validerDemande(Long requestId);
    public Request assignerDemandeAIngenieur(Long demandeId, Long ingenieurId, LocalDateTime plannedAt);
    List<Request> getAllRequests();

    void deleteEngineer(Long engineerId);


    Request updateStatus(Long id, RequestStatus status);

    List<User> getAllIngenieurs();
}
