package com.lingoala.notification.dto;

import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class NotificationIntentDto {

    private Long id;
    private String key;
}
