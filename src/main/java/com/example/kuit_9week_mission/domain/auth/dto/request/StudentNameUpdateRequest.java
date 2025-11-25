package com.example.kuit_9week_mission.domain.auth.dto.request;

import jakarta.validation.constraints.NotBlank;

public record StudentNameUpdateRequest(
        @NotBlank(message = "이름은 비어있을 수 없습니다.")
        String name
) {
}
