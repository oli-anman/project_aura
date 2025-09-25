package com.app.visitors.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class userDTO {
    private Long id;
    private String email;
    private String role;
}
