package com.dev.tn.service;

import com.dev.tn.entity.Intervention;
import com.dev.tn.entity.Request;
import com.dev.tn.enums.RequestStatus;

import java.util.List;

public interface IIngenieurService {
    public Intervention validateEndOfIntervention(Long interventionId);
    public Request updateRequestStatus(Long requestId, RequestStatus status);
    public List<Request> getRequestsForEngineer(Long engineerId) ;
}
