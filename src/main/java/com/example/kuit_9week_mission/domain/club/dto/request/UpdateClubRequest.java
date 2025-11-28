package com.example.kuit_9week_mission.domain.club.dto.request;

import jakarta.validation.constraints.NotBlank;

public record UpdateClubRequest(
        @NotBlank(message = "동아리 이름은 null이거나 공백이면 안 됨")
        String name,
        String description
) {

}
