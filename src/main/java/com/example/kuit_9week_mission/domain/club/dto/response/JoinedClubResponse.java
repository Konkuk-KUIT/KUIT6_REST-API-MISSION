package com.example.kuit_9week_mission.domain.club.dto.response;

import java.util.List;

public record JoinedClubResponse(
        String student_name,
        List<String> club_names
) {
}
