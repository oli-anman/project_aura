package com.app.visitors.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisiteursDTO {
    private Long id;
    private String fullName;
    private String idNumber;
    private String purpose;
    private String host;
    private LocalDateTime checkInTime;
}
