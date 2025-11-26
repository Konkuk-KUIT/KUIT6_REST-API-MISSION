package com.example.kuit_9week_mission.domain.club.dto;

import lombok.*;

@Data
@NoArgsConstructor

public class ClubUpdateRequest {
    private String clubName;
    private String description;
}
