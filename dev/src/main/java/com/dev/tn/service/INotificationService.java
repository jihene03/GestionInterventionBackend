package com.dev.tn.service;

import com.dev.tn.entity.Notification;

import java.util.List;

public interface INotificationService {
    public List<Notification> getNotificationsByUser(Long userId) ;
}
