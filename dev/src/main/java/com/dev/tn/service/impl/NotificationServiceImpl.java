package com.dev.tn.service.impl;

import com.dev.tn.entity.Notification;
import com.dev.tn.repository.NotificationRepository;
import com.dev.tn.service.INotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class NotificationServiceImpl  implements INotificationService {
    @Autowired
    private NotificationRepository notificationRepository;
    @Override
    public List<Notification> getNotificationsByUser(Long userId) {
        return notificationRepository.findByDestinataireIdOrderByCreatedAtDesc(userId);
    }
}
