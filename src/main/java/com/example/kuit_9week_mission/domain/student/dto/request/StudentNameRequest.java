package com.example.kuit_9week_mission.domain.student.dto.request;

import jakarta.validation.constraints.NotNull;

public record StudentNameRequest(
        @NotNull String name
) {
}
