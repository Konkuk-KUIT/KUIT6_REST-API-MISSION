package com.example.kuit_9week_mission.domain.club.model;

import java.util.List;

public record ClubList(
        List<Club> data,
        Long LastId,
        boolean hasNext
) {}
