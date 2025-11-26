package com.example.kuit_9week_mission.domain.club.model;

public record Club(
        Long clubId,
        String name,
        String description,
        ClubStatus status
){}
