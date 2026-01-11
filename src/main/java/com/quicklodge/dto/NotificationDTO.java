package com.quicklodge.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationDTO {
    
    private Long id;
    private Long userId;
    private String titre;
    private String message;
    private String typeNotification;
    private Boolean estLue;
    private String lienUrl;
    private LocalDateTime createdAt;
}
