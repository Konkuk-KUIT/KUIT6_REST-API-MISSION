package com.example.kuit_9week_mission.domain.auth.dto.response;

import com.example.kuit_9week_mission.domain.club.model.Club;

import java.util.List;

public record ClubScrollResponse(
        List<Club> data,
        Long lastId,
        boolean hasNext
) {
}