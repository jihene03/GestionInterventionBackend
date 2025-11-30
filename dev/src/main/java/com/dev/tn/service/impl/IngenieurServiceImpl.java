package com.dev.tn.service.impl;

import com.dev.tn.entity.Intervention;
import com.dev.tn.entity.Request;
import com.dev.tn.enums.InterventionStatus;
import com.dev.tn.enums.RequestStatus;
import com.dev.tn.repository.InterventionRepository;
import com.dev.tn.repository.RequestRepository;
import com.dev.tn.service.IIngenieurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class IngenieurServiceImpl  implements IIngenieurService {
    @Autowired
    private RequestRepository requestRepository;
    @Autowired
    private InterventionRepository interventionRepository;

   @Override
    public List<Request> getRequestsForEngineer(Long engineerId) {
        return requestRepository.findByAssignedEngineerId(engineerId);
    }

    @Override
    public Request updateRequestStatus(Long requestId, RequestStatus status) {
        Request request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        request.setStatus(status);
        return requestRepository.save(request); // ✅ persiste dans la base
    }

    @Override
    public Intervention validateEndOfIntervention(Long interventionId) {
        Intervention intervention = interventionRepository.findById(interventionId)
                .orElseThrow(() -> new RuntimeException("Intervention not found"));
        intervention.setStatus(InterventionStatus.TERMINEE);
        intervention.setEndDate(LocalDateTime.now());
        return interventionRepository.save(intervention);
    }
}
