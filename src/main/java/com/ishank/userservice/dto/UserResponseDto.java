package com.ishank.userservice.dto;

import lombok.*;

@Getter
@AllArgsConstructor
@Builder
public class UserResponseDto {

    private Long id;
    private String name;
    private String email;
}