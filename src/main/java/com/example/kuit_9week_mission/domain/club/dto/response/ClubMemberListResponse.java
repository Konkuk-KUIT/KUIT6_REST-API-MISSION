package com.example.kuit_9week_mission.domain.club.dto.response;

import java.util.List;

public record ClubMemberListResponse(
        String studentName,
        List<String> clubNames
) {
    public static ClubMemberListResponse of(String studentName, List<String> clubNames) {
        return new ClubMemberListResponse(studentName, clubNames);
    }
}
