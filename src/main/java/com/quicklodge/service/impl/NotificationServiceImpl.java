package com.quicklodge.service.impl;

import com.quicklodge.dto.NotificationDTO;
import com.quicklodge.entity.Notification;
import com.quicklodge.entity.User;
import com.quicklodge.exception.ResourceNotFoundException;
import com.quicklodge.repository.NotificationRepository;
import com.quicklodge.repository.UserRepository;
import com.quicklodge.service.NotificationService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class NotificationServiceImpl implements NotificationService {
    
    @Autowired
    private NotificationRepository notificationRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ModelMapper modelMapper;
    
    @Override
    public NotificationDTO createNotification(NotificationDTO notificationDTO) {
        User user = userRepository.findById(notificationDTO.getUserId())
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", notificationDTO.getUserId()));
        
        Notification notification = modelMapper.map(notificationDTO, Notification.class);
        notification.setUser(user);
        notification.setEstLue(false);
        notification.setCreatedAt(LocalDateTime.now());
        
        notification = notificationRepository.save(notification);
        return toDTO(notification);
    }
    
    @Override
    public List<NotificationDTO> getNotificationsByUser(Long userId) {
        return notificationRepository.findByUserId(userId).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<NotificationDTO> getUnreadNotificationsByUser(Long userId) {
        return notificationRepository.findByUserIdAndEstLue(userId, false).stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public void markAsRead(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
            .orElseThrow(() -> new ResourceNotFoundException("Notification", "id", notificationId));
        notification.setEstLue(true);
        notificationRepository.save(notification);
    }
    
    @Override
    public void markAllAsRead(Long userId) {
        List<Notification> notifications = notificationRepository.findByUserIdAndEstLue(userId, false);
        notifications.forEach(n -> n.setEstLue(true));
        notificationRepository.saveAll(notifications);
    }
    
    @Override
    public void deleteNotification(Long id) {
        Notification notification = notificationRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Notification", "id", id));
        notificationRepository.delete(notification);
    }
    
    private NotificationDTO toDTO(Notification notification) {
        NotificationDTO dto = modelMapper.map(notification, NotificationDTO.class);
        if (notification.getUser() != null) {
            dto.setUserId(notification.getUser().getId());
        }
        return dto;
    }
}
