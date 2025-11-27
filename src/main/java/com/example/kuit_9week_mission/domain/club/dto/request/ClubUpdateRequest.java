package com.example.kuit_9week_mission.domain.club.dto.request;

import jakarta.validation.constraints.NotNull;

public record ClubUpdateRequest(
        @NotNull(message = "이름 포함 필수")
        String name,
        @NotNull(message = "설명 포함 필수")
        String description
) {
}
