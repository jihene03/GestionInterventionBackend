package com.dev.tn.service.impl;

import com.dev.tn.entity.Request;
import com.dev.tn.enums.RequestStatus;
import com.dev.tn.entity.User;
import com.dev.tn.repository.RequestRepository;
import com.dev.tn.repository.UserRepository;
import com.dev.tn.service.IClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ClientServiceImpl implements IClientService {
    @Autowired
    private RequestRepository requestRepository;
    @Autowired
    private UserRepository userRepository;

    @Override
    public Request createRequest(Request request) {
        request.setStatus(RequestStatus.EN_ATTENTE);
        request.setCreatedAt(LocalDateTime.now());
        request.setUpdatedAt(LocalDateTime.now());
        return requestRepository.save(request);
    }


    @Override
    public List<Request> getClientRequests(Long clientId) {
        return requestRepository.findByClientId(clientId);
    }

    @Override
    public Request getRequestById(Long requestId) {
        return requestRepository.findById(requestId).orElseThrow(() -> new RuntimeException("Demande introuvable"));
    }
    @Override
    public RequestStatus getRequestStatus(Long requestId) {
        Request request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));
        return request.getStatus();
    }

    @Override
    public Long findClientIdByUsername(String username) {
        return 0L;
    }

    @Override
    public User findUserByUsername(String username) {
        return userRepository.findByEmail(username)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable : " + username));
    }




}
