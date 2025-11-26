package com.example.kuit_9week_mission.domain.club.dto.response;

import com.example.kuit_9week_mission.domain.club.model.Club;

public record ClubResponse (

Long clubId,
String name,
String description
){
    public static ClubResponse from(Long clubId,
                                    String name,
                                    String description) {
        return new ClubResponse(
                clubId, name, description
        );
    }}
