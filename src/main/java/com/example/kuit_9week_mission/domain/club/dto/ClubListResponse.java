package com.example.kuit_9week_mission.domain.club.dto;

import com.example.kuit_9week_mission.domain.club.repository.ClubRepository;

import java.util.List;

public record ClubListResponse(
        List<ClubResponse> data,
        Long lastId,
        boolean hasNext
) {
}
