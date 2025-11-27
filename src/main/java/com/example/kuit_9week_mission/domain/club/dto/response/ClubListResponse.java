package com.example.kuit_9week_mission.domain.club.dto.response;

import com.example.kuit_9week_mission.domain.club.model.Club;

import java.util.List;

public record ClubListResponse<T>(
        List<T> data,
        Long lastId,
        boolean hasNext
) {
}
