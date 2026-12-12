package com.lingoala.notification.dto;

import lombok.*;

import java.util.UUID;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ReceiverDto {

    private UUID userId;
}
