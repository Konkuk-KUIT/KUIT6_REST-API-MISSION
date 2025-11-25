package com.example.kuit_9week_mission.domain.auth.dto.response;

import java.util.List;

public record MyClubsResponse(
        String studentName,
        List<String> clubNames
) {
}
