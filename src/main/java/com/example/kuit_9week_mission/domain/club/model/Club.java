package com.example.kuit_9week_mission.domain.club.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Club(
        Long clubId,
        String name,
        String description,
        ClubStatus status
) {
}
