package com.example.kuit_9week_mission.domain.club.dto;

import jakarta.validation.constraints.NotNull;

public record ClubRequest(
        @NotNull String name,
        @NotNull String description
) {
}
