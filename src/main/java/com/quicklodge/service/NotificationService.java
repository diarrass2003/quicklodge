package com.quicklodge.service;

import com.quicklodge.dto.NotificationDTO;

import java.util.List;

public interface NotificationService {
    
    NotificationDTO createNotification(NotificationDTO notificationDTO);
    
    List<NotificationDTO> getNotificationsByUser(Long userId);
    
    List<NotificationDTO> getUnreadNotificationsByUser(Long userId);
    
    void markAsRead(Long notificationId);
    
    void markAllAsRead(Long userId);
    
    void deleteNotification(Long id);
}
