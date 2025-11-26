package com.example.kuit_9week_mission.domain.club.dto.request;

import com.example.kuit_9week_mission.domain.club.model.Club;

public record ClubUpdateRequest(
        String name,
        String description
) {
    public static ClubUpdateRequest from(String name,String description) {
        return new ClubUpdateRequest(name, description);
    }
}
