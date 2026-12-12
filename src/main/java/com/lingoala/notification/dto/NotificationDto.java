package com.lingoala.notification.dto;

import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class NotificationDto {

    private Long id;
    private NotificationIntentDto intent;
    private ReceiverDto receiver;
    private String title;
    private String message;
}
