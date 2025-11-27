package com.example.kuit_9week_mission.domain.club.dto.response;

import com.example.kuit_9week_mission.domain.club.model.Club;
import com.example.kuit_9week_mission.domain.club.model.ClubStatus;

public record ClubInfoResponse(
        Long clubId,
        String name,
        String description
) {
    public static ClubInfoResponse from(Club club) {
        return new ClubInfoResponse(club.clubId(), club.name(), club.description());
    }
}
