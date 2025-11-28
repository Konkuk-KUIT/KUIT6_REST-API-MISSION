package com.example.kuit_9week_mission.domain.club.dto;

import java.util.List;

public record MyClubResponse(
        String studentName,
        List<String> clubNames
) {
}
