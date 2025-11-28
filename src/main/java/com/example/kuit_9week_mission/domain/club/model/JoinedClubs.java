package com.example.kuit_9week_mission.domain.club.model;

import java.util.List;

public record JoinedClubs(
        String studentName,
        List<String> clubNames
) { }
