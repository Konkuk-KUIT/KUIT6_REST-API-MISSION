package com.example.kuit_9week_mission.domain.club.dto.request;

import com.example.kuit_9week_mission.domain.club.model.ClubStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ClubCursorRequest(
        @NotNull(message = "cursor값은 필수")
        @Positive(message = "cursor 값은 양수")
        Long cursor,
        @NotNull(message = "status 값은 필수")
        ClubStatus status
) {
}
