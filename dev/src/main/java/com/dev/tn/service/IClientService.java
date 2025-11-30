package com.dev.tn.service;

import com.dev.tn.entity.Request;
import com.dev.tn.entity.User;
import com.dev.tn.enums.RequestStatus;

import java.util.List;

public interface IClientService {
   public  Request createRequest(Request request);
    public List<Request> getClientRequests(Long clientId) ;
    public Request getRequestById(Long requestId);
    RequestStatus getRequestStatus(Long requestId);
    Long findClientIdByUsername(String username);
    User findUserByUsername(String username);
}
